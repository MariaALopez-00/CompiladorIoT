#!/usr/bin/env sh
set -eu

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
ANTLR_JAR="$ROOT_DIR/tools/antlr-4.13.1-complete.jar"

"$ROOT_DIR/scripts/generate.sh"
mkdir -p "$ROOT_DIR/build/classes"

find "$ROOT_DIR/build/generated" "$ROOT_DIR/src/main/java" -name "*.java" > "$ROOT_DIR/build/sources.txt"

javac -cp "$ANTLR_JAR" -d "$ROOT_DIR/build/classes" @"$ROOT_DIR/build/sources.txt"

echo "Compilacion Java completada en build/classes"
