@echo off
setlocal

if not exist out\principal\Main.class (
    echo Primero ejecuta compilar.bat
    exit /b 1
)

java -cp "out;lib\*" principal.Main
