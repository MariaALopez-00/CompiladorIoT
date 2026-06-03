#!/usr/bin/env sh
set -eu

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
ANTLR_JAR="$ROOT_DIR/tools/antlr-4.13.1-complete.jar"

if [ ! -d "$ROOT_DIR/build/classes" ]; then
  "$ROOT_DIR/scripts/compile.sh"
fi

java -cp "$ROOT_DIR/build/classes:$ANTLR_JAR" org.gr.compiler.Main "$@"
