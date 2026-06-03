#!/usr/bin/env sh
set -eu

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
ANTLR_JAR="$ROOT_DIR/tools/antlr-4.13.1-complete.jar"

if [ ! -f "$ANTLR_JAR" ]; then
  "$ROOT_DIR/scripts/setup.sh"
fi

mkdir -p "$ROOT_DIR/build/generated"
java -jar "$ANTLR_JAR" \
  -Dlanguage=Java \
  -visitor \
  -listener \
  -package org.gr.compiler.antlr \
  -o "$ROOT_DIR/build/generated" \
  "$ROOT_DIR/grammar/ProjectDsl.g4"

echo "Codigo ANTLR generado en build/generated"
