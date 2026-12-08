#!/usr/bin/env python

""" Run the JSF demos and use them the way a browser would.

The main build only compiles them; this serves the Faces webapps under
src/main/resources/jsf in embedded Tomcat with Mojarra and Weld
(jsf_runtime/pom.xml) and drives each one over HTTP: fill in a form, press
a button or a link, and check the page that comes back.

Steps: resolve the server's jars with maven, compile the JSF sources and
jsf_runtime/JsfServer.java against them, stage every webapp with its own
classes and the Faces and CDI jars, start the server on a free port, run
the checks, stop the server. Writes out/jsf_runtime/report.txt on success.
Everything but the report is built in a temporary folder. File arguments
are ignored. """

import glob
import http.cookiejar
import os
import re
import shutil
import subprocess
import sys
import tempfile
import urllib.parse
import urllib.request
from html.parser import HTMLParser
from typing import TYPE_CHECKING, override

if TYPE_CHECKING:
    from collections.abc import Callable
    from typing import IO

REPORT = os.path.join("out", "jsf_runtime", "report.txt")
JAVA_SRC = os.path.join("src", "main", "java")
WEB = os.path.join("src", "main", "resources", "jsf", "resources", "jsf")
SOL = "solutions_and_examples"
# jars a webapp carries itself, so that their container initializers run in it
WEBAPP_JARS = ("jakarta.faces-", "weld-servlet-shaded-")
TIMEOUT = 60


def sol(name: str) -> tuple[str, list[str], list[str]]:
    """ a webapp of solutions_and_examples: its content, packages and resource folders """
    package = os.path.join("jsf", SOL, name)
    packages = [package] if os.path.isdir(os.path.join(JAVA_SRC, package)) else []
    return os.path.join(WEB, SOL, name, "WebContent"), packages, []


# name: (web content, class packages, folders whose .properties go to WEB-INF/classes)
WEBAPPS: dict[str, tuple[str, list[str], list[str]]] = {
    **{name: sol(name) for name in ("ex1", "ex2", "ex3", "ex4", "ex5", "ex6", "ex8", "AjaxComponents")},
    "ex7": (sol("ex7")[0], sol("ex7")[1], [os.path.join(WEB, SOL, "ex7", "src")]),
    "jsfclass": (os.path.join(WEB, "jsf_vs_jsp", "jsfclass", "WebContent"),
                 [os.path.join("jsf", "jsf_vs_jsp", "jsfclass")], []),
    "cdstore": (os.path.join(WEB, "examples", "webapp"),
                [os.path.join("jsf", "examples"), os.path.join("com", "arcmind")], []),
}


def run(args: list[str]) -> None:
    """ run a command, aborting the build on failure """
    ret = subprocess.call(args)
    if ret != 0:
        sys.exit(ret)


class Work:
    """ the temporary folder everything is built and served from """

    def __init__(self, root: str) -> None:
        self.classpath = os.path.join(root, "classpath.txt")
        self.classes = os.path.join(root, "classes")
        self.apps = os.path.join(root, "apps")
        self.tomcat = os.path.join(root, "tomcat")
        self.log = os.path.join(root, "server.log")


def build(work: Work) -> list[str]:
    """ resolve the server's jars and compile the demos and the server; returns the classpath """
    run(["mvn", "--batch-mode", "--errors", "--no-transfer-progress", "-f", os.path.join("jsf_runtime", "pom.xml"),
         "org.apache.maven.plugins:maven-dependency-plugin:build-classpath",
         f"-Dmdep.outputFile={work.classpath}"])
    with open(work.classpath, encoding="utf-8") as stream:
        jars = stream.read().strip().split(os.pathsep)
    sources = [os.path.join("jsf_runtime", "JsfServer.java")]
    for top in ("jsf", "com"):
        sources += sorted(glob.glob(os.path.join(JAVA_SRC, top, "**", "*.java"), recursive=True))
    run(["javac", "-Werror", "-Xlint:all", "-cp", os.pathsep.join(jars), *sources, "-d", work.classes])
    return jars


def stage(work: Work, jars: list[str]) -> None:
    """ lay out every webapp the way it would be deployed """
    webapp_jars = [jar for jar in jars if os.path.basename(jar).startswith(WEBAPP_JARS)]
    for name, (content, packages, resources) in WEBAPPS.items():
        app = os.path.join(work.apps, name)
        shutil.copytree(content, app, ignore=shutil.ignore_patterns("*.jsp"))
        lib = os.path.join(app, "WEB-INF", "lib")
        classes = os.path.join(app, "WEB-INF", "classes")
        os.makedirs(lib, exist_ok=True)
        os.makedirs(classes, exist_ok=True)
        for jar in webapp_jars:
            shutil.copy(jar, lib)
        for package in packages:
            shutil.copytree(os.path.join(work.classes, package), os.path.join(classes, package), dirs_exist_ok=True)
        for folder in resources:
            for properties in glob.glob(os.path.join(folder, "*.properties")):
                shutil.copy(properties, classes)


class Forms(HTMLParser):
    """ the forms of a page: their action and the values their inputs carry """

    def __init__(self, html: str) -> None:
        super().__init__()
        self.forms: dict[str, tuple[str, dict[str, str]]] = {}
        self.current: str | None = None
        self.feed(html)

    @override
    def handle_starttag(self, tag: str, attrs: list[tuple[str, str | None]]) -> None:
        attributes = {key: value or "" for key, value in attrs}
        if tag == "form":
            self.current = attributes.get("id", "")
            self.forms[self.current] = (attributes.get("action", ""), {})
        elif (tag == "input" and self.current is not None and "name" in attributes
              and attributes.get("type") not in ("submit", "image")):
            self.forms[self.current][1][attributes["name"]] = attributes.get("value", "")


class Browser:
    """ one user: a cookie jar (the session) and the page last shown """

    def __init__(self, base: str, path: str) -> None:
        self.base = base
        self.opener = urllib.request.build_opener(urllib.request.HTTPCookieProcessor(http.cookiejar.CookieJar()))
        self.url = ""
        self.html = ""
        self.get(path)

    def get(self, path: str) -> None:
        """ open a page """
        with self.opener.open(self.base + path, timeout=TIMEOUT) as response:
            self.url = response.geturl()
            body: bytes = response.read()
            self.html = body.decode()

    def press(self, form: str, values: dict[str, str] | None = None, button: str = "") -> None:
        """ fill in a form and press a button or a link (a link posts its own id) """
        action, fields = Forms(self.html).forms[form]
        data = {**fields, **(values or {})}
        if button:
            data[button] = button
        request = urllib.request.Request(urllib.parse.urljoin(self.url, action), urllib.parse.urlencode(data).encode())
        with self.opener.open(request, timeout=TIMEOUT) as response:
            self.url = response.geturl()
            body: bytes = response.read()
            self.html = body.decode()

    def ajax(self, form: str, source: str, render: str, values: dict[str, str]) -> str:
        """ send what a Faces ajax request sends on keyup; returns the partial response """
        action, fields = Forms(self.html).forms[form]
        data = {**fields, **values, "jakarta.faces.partial.ajax": "true", "jakarta.faces.source": source,
                "jakarta.faces.partial.execute": source, "jakarta.faces.partial.render": render,
                "jakarta.faces.behavior.event": "keyup"}
        request = urllib.request.Request(urllib.parse.urljoin(self.url, action), urllib.parse.urlencode(data).encode(),
                                         {"Faces-Request": "partial/ajax"})
        with self.opener.open(request, timeout=TIMEOUT) as response:
            body: bytes = response.read()
            return body.decode()

    def button(self, label: str) -> str:
        """ the name of the submit button showing this label """
        match = re.search(rf'type="submit" name="([^"]+)" value="{re.escape(label)}"', self.html)
        return match.group(1) if match else f"<no button {label}>"

    def link(self, label: str) -> str:
        """ the id of the command link showing this label """
        match = re.search(rf'id="([^"]+)"[^>]*>{re.escape(label)}</a>', self.html)
        return match.group(1) if match else f"<no link {label}>"

    def text(self) -> str:
        """ the page without its markup """
        return re.sub(r"\s+", " ", re.sub(r"<[^>]+>", " ", self.html)).strip()


def checks(base: str) -> list[tuple[str, Callable[[], tuple[bool, str]]]]:
    """ each demo's behavior: a name, and a test returning (passed, what was seen) """

    def ex1() -> tuple[bool, str]:
        b = Browser(base, "ex1/")
        return "Hello, JSF World!" in b.html, b.text()

    def ex2() -> tuple[bool, str]:
        b = Browser(base, "ex2/index.xhtml")
        return b.html.count('type="submit"') == 5, b.text()

    def ex3() -> tuple[bool, str]:
        b = Browser(base, "ex3/index.xhtml")
        # every key finishes the pending operation, so each one must be the
        # right one: ((7 - 2) * 3) / 5 = 3, and after "=" a new 4 stands alone
        for value, key in (("7", "minus"), ("2", "times"), ("3", "div"), ("5", "eq")):
            b.press("calc", {"calc:displayValue": value}, f"calc:{key}")
        chained = 'value="3.0"' in b.html
        b.press("calc", {"calc:displayValue": "4"}, "calc:eq")
        return chained and 'value="4.0"' in b.html, b.text()

    def ex4() -> tuple[bool, str]:
        b = Browser(base, "ex4/index.xhtml")
        hidden = "p2.gif" not in b.html
        b.press("calc", button="calc:flipModeLink")
        return hidden and "p2.gif" in b.html, b.text()

    def ex5() -> tuple[bool, str]:
        b = Browser(base, "ex5/index.xhtml")
        b.press("ageForm", {"ageForm:userAge": "3"}, "ageForm:birthday")
        return b.html.count("candle_on.gif") == 3, b.text()

    def ex6(page: str) -> Callable[[], tuple[bool, str]]:
        def test() -> tuple[bool, str]:
            b = Browser(base, f"ex6/{page}")
            b.press("ageForm", {"ageForm:userAge": "200"}, "ageForm:birthday")
            refused = "candle_on.gif" not in b.html and "color: red" in b.html
            b.press("ageForm", {"ageForm:userAge": "2"}, "ageForm:birthday")
            return refused and b.html.count("candle_on.gif") == 2, b.text()
        return test

    def ex7() -> tuple[bool, str]:
        b = Browser(base, "ex7/index.xhtml")
        english = "How old are you?" in b.html and '<body dir="ltr"' in b.html
        b.press("ageForm", button=b.link("he"))
        return english and '<body dir="rtl"' in b.html, b.text()

    def ex8() -> tuple[bool, str]:
        b = Browser(base, "ex8/index.xhtml")
        guarded = "loginForm" in b.html
        b.get("ex8/login.xhtml")
        b.press("loginForm", {"loginForm:userName": "a", "loginForm:password": "b"}, b.button("Login"))
        refused = "incorrect" in b.html
        b.press("loginForm", {"loginForm:userName": "dan", "loginForm:password": "dan"}, b.button("Login"))
        return guarded and refused and "ageForm" in b.html, b.text()

    def autocomplete() -> tuple[bool, str]:
        b = Browser(base, "AjaxComponents/autocomplete.xhtml")
        reply = b.ajax("form", "form:personName", "form:suggestions", {"form:personName": "Ro"})
        return "Ron" in reply and "Romeo" in reply and "Ran" not in reply, reply

    def greeting() -> tuple[bool, str]:
        b = Browser(base, "jsfclass/greeting.xhtml")
        form = next(iter(Forms(b.html).forms))
        name, cell = [field for field in Forms(b.html).forms[form][1] if field.startswith(form + ":")][:2]
        b.press(form, {name: "Dana", cell: "054"}, b.button("greet"))
        problem = "must contain" in b.html
        b.press(form, {name: "Dana", cell: "054-1234"}, b.button("greet"))
        return problem and "Dana" in b.text() and form not in b.html, b.text()

    def cdstore() -> tuple[bool, str]:
        b = Browser(base, "cdstore/backend/cdForm.xhtml")
        b.press("cdForm", {"cdForm:title": "Kind of Blue", "cdForm:artist": "Miles Davis", "cdForm:price": "9.99"},
                "cdForm:submitAdd")
        listed = "Kind of Blue" in b.html and "Scarecrow" in b.html
        b.get("cdstore/cdstore/store.xhtml")
        b.press("cartForm", {"title": "Scarecrow", "price": "15.89", "artist": "Garth Brooks"}, b.link("Scarecrow"))
        b.get("cdstore/cdstore/showCart.xhtml")
        return listed and "Scarecrow" in b.html, b.text()

    return [("ex1 hello world", ex1), ("ex2 calculator layout", ex2), ("ex3 calculator", ex3),
            ("ex4 scientific mode", ex4), ("ex5 cake from java", ex5),
            ("ex6 range validator", ex6("index-a.xhtml")), ("ex6 validator method", ex6("index-b.xhtml")),
            ("ex7 hebrew is right to left", ex7), ("ex8 login guard", ex8),
            ("ajax autocomplete", autocomplete), ("jsf_vs_jsp greeting", greeting), ("cd store", cdstore)]


def serve(work: Work, jars: list[str], log: IO[str]) -> tuple[subprocess.Popen[str], int]:
    """ start the server; returns it and its port """
    server = subprocess.Popen(["java", "-cp", os.pathsep.join([work.classes, *jars]), "JsfServer", work.apps, work.tomcat],
                              stdout=subprocess.PIPE, stderr=log, text=True)
    assert server.stdout is not None
    for line in server.stdout:
        if line.startswith("port "):
            return server, int(line.split()[1])
    server.wait()
    with open(work.log, encoding="utf-8") as stream:
        sys.exit(f"the server did not start:\n{stream.read()}")


def run_checks(base: str) -> list[str]:
    """ run every check against the server at base; returns the names of those that failed """
    failed: list[str] = []
    for name, test in checks(base):
        try:
            passed, seen = test()
        except OSError as error:
            passed, seen = False, str(error)
        print(f"{'ok  ' if passed else 'FAIL'} {name}")
        if not passed:
            failed.append(name)
            print(f"     saw: {seen[:500]}")
    return failed


def main() -> None:
    """ main entry point """
    with tempfile.TemporaryDirectory(prefix="jsf_runtime_") as root:
        work = Work(root)
        os.makedirs(work.classes)
        jars = build(work)
        stage(work, jars)
        with open(work.log, "w", encoding="utf-8") as log:
            server, port = serve(work, jars, log)
            try:
                failed = run_checks(f"http://localhost:{port}/")
            finally:
                server.terminate()
                server.wait()
        with open(work.log, encoding="utf-8") as stream:
            server_log = stream.read()
    severe = [line for line in server_log.splitlines() if line.startswith("SEVERE")]
    if failed or severe:
        print(server_log)
        sys.exit(f"{len(failed)} demo check(s) failed, {len(severe)} server error(s); the server's log is above")
    os.makedirs(os.path.dirname(REPORT), exist_ok=True)
    with open(REPORT, "w", encoding="utf-8") as stream:
        stream.write(f"{len(WEBAPPS)} webapps served, all demo checks passed\n")


if __name__ == "__main__":
    main()
