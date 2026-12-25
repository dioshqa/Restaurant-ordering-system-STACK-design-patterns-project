#!/bin/bash
set -e
cd "$(dirname "$0")"
JDK="${JAVA_HOME:-}"
if [ ! -x "$JDK/bin/javac" ]; then JDK="$(/usr/libexec/java_home -v 17+ 2>/dev/null || true)"; fi
if [ ! -x "$JDK/bin/javac" ]; then
 for candidate in "$HOME"/.vscode/extensions/redhat.java-*/jre/*; do
  if [ -x "$candidate/bin/javac" ]; then JDK="$candidate"; fi
 done
fi
if [ -x "$JDK/bin/javac" ]; then JAVAC="$JDK/bin/javac"; JAVA="$JDK/bin/java"; else JAVAC=javac; JAVA=java; fi
mkdir -p bin
"$JAVAC" -encoding UTF-8 -cp 'lib/*' -d bin src/restaurantorderingsystems/*.java
if [ "${1:-}" = --compile-only ]; then exit 0; fi
exec "$JAVA" -cp 'bin:lib/*' restaurantorderingsystems.WebServer "$@"
