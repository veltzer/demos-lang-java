#!/usr/bin/env python

""" Compile every Java source under src/ together, reproducing the Makefile's
`javac -Werror -Xlint:all <all sources> -d out/classes`, against the libraries
pom.xml declares. Maven only resolves them (dependency:build-classpath); javac
is run once over the whole source set (types reference each other, so a
per-file build would not work). File arguments are ignored. """

import glob
import os
import subprocess
import sys

OUT = os.path.join("out", "classes")
CLASSPATH = os.path.join("out", "classpath.txt")


def run(args: list[str]) -> None:
    """ run a command, aborting the build on failure """
    ret = subprocess.call(args)
    if ret != 0:
        sys.exit(ret)


def main() -> None:
    """ main entry point """
    sources = sorted(glob.glob(os.path.join("src", "**", "*.java"), recursive=True))
    if not sources:
        return
    os.makedirs(OUT, exist_ok=True)
    # the plugin by its coordinates, not the "dependency:" prefix, which
    # maven must first look up in the plugin groups' metadata
    run(["mvn", "--batch-mode", "--errors", "--no-transfer-progress",
         "org.apache.maven.plugins:maven-dependency-plugin:build-classpath",
         f"-Dmdep.outputFile={CLASSPATH}"])
    with open(CLASSPATH, encoding="utf-8") as stream:
        classpath = stream.read().strip()
    run(["javac", "-Werror", "-Xlint:all", "-cp", classpath, *sources, "-d", OUT])


if __name__ == "__main__":
    main()
