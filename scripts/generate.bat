@echo off
setlocal

set "ROOT_DIR=%~dp0.."
set "ANTLR_JAR=%ROOT_DIR%\tools\antlr-4.13.1-complete.jar"

if not exist "%ANTLR_JAR%" (
  call "%ROOT_DIR%\scripts\setup.bat"
  if errorlevel 1 exit /b 1
)

if not exist "%ROOT_DIR%\build\generated" mkdir "%ROOT_DIR%\build\generated"

java -jar "%ANTLR_JAR%" -Dlanguage=Java -visitor -listener -package org.gr.compiler.antlr -o "%ROOT_DIR%\build\generated" "%ROOT_DIR%\grammar\ProjectDsl.g4"
if errorlevel 1 exit /b 1

echo Codigo ANTLR generado en build\generated
