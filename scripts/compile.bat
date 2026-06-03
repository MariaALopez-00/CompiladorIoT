@echo off
setlocal

set "ROOT_DIR=%~dp0.."
set "ANTLR_JAR=%ROOT_DIR%\tools\antlr-4.13.1-complete.jar"

call "%ROOT_DIR%\scripts\generate.bat"
if errorlevel 1 exit /b 1

if not exist "%ROOT_DIR%\build\classes" mkdir "%ROOT_DIR%\build\classes"

if exist "%ROOT_DIR%\build\sources.txt" del "%ROOT_DIR%\build\sources.txt"
dir /s /b "%ROOT_DIR%\build\generated\*.java" > "%ROOT_DIR%\build\sources.txt"
dir /s /b "%ROOT_DIR%\src\main\java\*.java" >> "%ROOT_DIR%\build\sources.txt"

javac -cp "%ANTLR_JAR%" -d "%ROOT_DIR%\build\classes" @"%ROOT_DIR%\build\sources.txt"
if errorlevel 1 exit /b 1

echo Compilacion Java completada en build\classes
