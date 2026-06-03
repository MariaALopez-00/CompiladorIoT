#!/usr/bin/env sh
set -eu

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
ANTLR_JAR="$ROOT_DIR/tools/antlr-4.13.1-complete.jar"
URL="https://repo1.maven.org/maven2/org/antlr/antlr4/4.13.1/antlr4-4.13.1-complete.jar"

if [ -f "$ANTLR_JAR" ]; then
  echo "ANTLR ya existe en tools/."
  exit 0
fi

mkdir -p "$ROOT_DIR/tools"
echo "Descargando ANTLR..."
curl -fsSL "$URL" -o "$ANTLR_JAR"
echo "Listo: $ANTLR_JAR"
