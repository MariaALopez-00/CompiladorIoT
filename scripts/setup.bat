@echo off
setlocal

set "ROOT_DIR=%~dp0.."
set "ANTLR_JAR=%ROOT_DIR%\tools\antlr-4.13.1-complete.jar"
set "URL=https://repo1.maven.org/maven2/org/antlr/antlr4/4.13.1/antlr4-4.13.1-complete.jar"

if exist "%ANTLR_JAR%" (
  echo ANTLR ya existe en tools\
  exit /b 0
)

if not exist "%ROOT_DIR%\tools" mkdir "%ROOT_DIR%\tools"
echo Descargando ANTLR...
powershell -NoProfile -ExecutionPolicy Bypass -Command "Invoke-WebRequest -Uri '%URL%' -OutFile '%ANTLR_JAR%'"
if errorlevel 1 exit /b 1

echo Listo: %ANTLR_JAR%
