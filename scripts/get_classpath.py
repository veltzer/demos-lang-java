#!/usr/bin/env python

""" Create a valid java classpath from a list of jars. """

import sys  # for argv

print(':'.join(sys.argv[1:]))
