#!/usr/bin/env python

""" Run the Spring demos and check what they print.

The main build only compiles them; this runs every standalone Spring demo
(a class with a main under src/main/java/spring) and checks its output:
the lines it must print, in order, and how it must end.

Most demos end by themselves with exit code 0. Some are expected to fail -
spring.tests.abstractclassproblem exists to show the AbstractMethodError of
an abstract method Spring cannot implement. Some never end by themselves -
ex1 sleeps so that JConsole can look at its MBean, the scheduling demo
waits for its timers - and pass as soon as their lines appeared.

Steps: resolve the libraries of pom.xml with maven, compile the Spring
sources against them, run the demos (several at a time), report. Everything
but out/spring_runtime/report.txt is built in a temporary folder. File
arguments are ignored. """

import concurrent.futures
import glob
import itertools
import os
import queue
import re
import subprocess
import sys
import tempfile
import threading
import time
from dataclasses import dataclass, field
from typing import IO

REPORT = os.path.join("out", "spring_runtime", "report.txt")
JAVA_SRC = os.path.join("src", "main", "java")
RESOURCES = os.path.join("src", "main", "resources")
TIMEOUT = 120
WORKERS = 4


@dataclass
class Demo:
    """ a main class, the lines it prints (regular expressions, in order) and how it ends """
    main: str
    lines: list[str]
    # "exit": exits with 0; "fail": exits non-zero printing error; "runs": passes once the lines appeared
    ends: str = "exit"
    error: str = ""
    jvm: list[str] = field(default_factory=list)


SORTED = [r"^Sorted: false$", r"^Sorted: true$"]
BOOKS = [r"^Current books in BookStore:$", r"^BookDTO:title\d+ by:\w+ price:5\.0$",
         r"^Current books in BookStore with price bellow 50:$", r"^BookDTO:title\d+ by:\w+ price:5\.0$"]


def demos(weaver: str) -> list[Demo]:
    """ every demo with a main; spring.manyfactories.MyNewClass has an empty one """
    return [
        Demo("spring.aop.test.Main", [r"^1$", r"^4$", r"^4$"]),
        Demo("spring.beanfactory.test.Main", [*SORTED, r"^sum of all prices is \d"]),
        Demo("spring.beanfactory_b.test.Main", SORTED),
        Demo("spring.ex1.test.Main", [*SORTED, r"^\d+\.\d+$"], ends="runs"),
        Demo("spring.ex1_b.test.Main", [*SORTED, r"^\d+\.\d+$"], ends="runs"),
        Demo("spring.ex1_b.test.OneWayMain", SORTED),
        Demo("spring.ex1_b.test.SimpleMain", [r"^item count: 3001, total price \d"]),
        Demo("spring.jdbc.test.Main", [*BOOKS, r"^Customer: .*name=Shimi", r"^Customer: .*name=Shimi", r"^Updating Book$"]),
        Demo("spring.jdbc2.test.Main", [*BOOKS, r"^Customer: .*name=Ido", r"^Updating Book$"]),
        Demo("spring.jdbc3.test.Main", BOOKS),
        Demo("spring.manyfactories.Main", [r"^second worker working$"]),
        Demo("spring.tests.Main", [r"DefaultListableBeanFactory.*defining beans \[now,myBean", r"^5$"]),
        Demo("spring.tests.MultiXmlMain", [r"^x1 from beans3\.xml and x2$"]),
        Demo("spring.tests.abstractclassproblem.Main", [r"^looked up by a lookup method$"],
             ends="fail", error="java.lang.AbstractMethodError"),
        Demo("spring.tests.adv_app_ctx.AdvancedAppContext", [r"^I found out\.\.\. something happened to "]),
        Demo("spring.tests.aop.AspectMain", [r"^before execution\(MyBean\.getD\(\)\)$", r"^instance \d+$",
                                             r"^after execution\(MyBean\.getD\(\)\)$",
                                             r"^3 methods were invoked on spring\.tests\.MyBean"]),
        Demo("spring.tests.component_scan.Main", [r"^doing something with from dao: 7$"]),
        Demo("spring.tests.configurable.Main", [r"^configured by spring - 42$"],
             jvm=[f"-javaagent:{weaver}",
                  "-Dorg.aspectj.weaver.loadtime.configuration=spring/tests/configurable/aop.xml"]),
        Demo("spring.tests.scheduling.Scheduling", [r"^quartz job doing something", r"^JustSomeClass being called directly"],
             ends="runs"),
    ]


def run(args: list[str]) -> None:
    """ run a command, aborting the build on failure """
    ret = subprocess.call(args)
    if ret != 0:
        sys.exit(ret)


def build(root: str) -> list[str]:
    """ resolve the libraries and compile the Spring demos; returns the classpath to run them with """
    classpath_file = os.path.join(root, "classpath.txt")
    classes = os.path.join(root, "classes")
    run(["mvn", "--batch-mode", "--errors", "--no-transfer-progress",
         "org.apache.maven.plugins:maven-dependency-plugin:build-classpath",
         f"-Dmdep.outputFile={classpath_file}"])
    with open(classpath_file, encoding="utf-8") as stream:
        jars = stream.read().strip().split(os.pathsep)
    sources = sorted(glob.glob(os.path.join(JAVA_SRC, "spring", "**", "*.java"), recursive=True))
    run(["javac", "-Werror", "-Xlint:all", "-cp", os.pathsep.join(jars), *sources, "-d", classes])
    return [classes, RESOURCES, *jars]


def pump(stream: IO[str], lines: queue.Queue[str | None]) -> None:
    """ copy a process' output into a queue, None at its end """
    for line in stream:
        lines.put(line.rstrip("\n"))
    lines.put(None)


def check(demo: Demo, classpath: list[str]) -> tuple[bool, str]:
    """ run one demo; returns (passed, what it printed) """
    process = subprocess.Popen(["java", *demo.jvm, "-cp", os.pathsep.join(classpath), demo.main],
                               stdin=subprocess.DEVNULL, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True)
    assert process.stdout is not None
    lines: queue.Queue[str | None] = queue.Queue()
    threading.Thread(target=pump, args=(process.stdout, lines), daemon=True).start()
    seen: list[str] = []
    expected = list(demo.lines)
    deadline = time.monotonic() + TIMEOUT
    ended = False
    while time.monotonic() < deadline:
        try:
            line = lines.get(timeout=1)
        except queue.Empty:
            continue
        if line is None:
            ended = True
            break
        seen.append(line)
        if expected and re.search(expected[0], line):
            expected.pop(0)
        if not expected and demo.ends == "runs":
            break
    if not ended:
        process.kill()
    code = process.wait()
    output = "\n".join(seen)
    if expected:
        return False, f"never printed {expected[0]!r}:\n{output}"
    if demo.ends == "exit" and code != 0:
        return False, f"exit code {code}:\n{output}"
    if demo.ends == "fail" and (code == 0 or demo.error not in output):
        return False, f"expected to fail with {demo.error}, exit code {code}:\n{output}"
    if demo.ends == "runs" and ended:
        return False, f"ended (exit code {code}) though it should keep running:\n{output}"
    return True, output


def main() -> None:
    """ main entry point """
    with tempfile.TemporaryDirectory(prefix="spring_runtime_") as root:
        classpath = build(root)
        weaver = next(jar for jar in classpath if os.path.basename(jar).startswith("aspectjweaver-"))
        all_demos = demos(weaver)
        with concurrent.futures.ThreadPoolExecutor(WORKERS) as pool:
            results = list(pool.map(check, all_demos, itertools.repeat(classpath)))
    failed = 0
    for demo, (passed, output) in zip(all_demos, results, strict=True):
        print(f"{'ok  ' if passed else 'FAIL'} {demo.main}")
        if not passed:
            failed += 1
            print("     " + output[-3000:].replace("\n", "\n     "))
    if failed:
        sys.exit(f"{failed} of {len(all_demos)} Spring demos misbehaved")
    os.makedirs(os.path.dirname(REPORT), exist_ok=True)
    with open(REPORT, "w", encoding="utf-8") as stream:
        stream.write(f"{len(all_demos)} Spring demos ran as expected\n")


if __name__ == "__main__":
    main()
