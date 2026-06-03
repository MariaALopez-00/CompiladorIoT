@echo off
setlocal

set "ROOT_DIR=%~dp0.."
set "ANTLR_JAR=%ROOT_DIR%\tools\antlr-4.13.1-complete.jar"

if not exist "%ROOT_DIR%\build\classes" (
  call "%ROOT_DIR%\scripts\compile.bat"
  if errorlevel 1 exit /b 1
)

java -cp "%ROOT_DIR%\build\classes;%ANTLR_JAR%" org.gr.compiler.Main %*
