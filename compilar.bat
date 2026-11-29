@echo off
setlocal enabledelayedexpansion

if not exist out mkdir out

set FUENTES=
for /r src %%f in (*.java) do set FUENTES=!FUENTES! "%%f"

javac -encoding UTF-8 -cp "lib\*" -d out %FUENTES%
if errorlevel 1 (
    echo Error de compilacion.
    exit /b 1
)
echo Compilacion terminada correctamente.
