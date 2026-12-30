@echo off
title Deep Packet Inspection System
if not exist out mkdir out
echo Compiling Java project...
javac -d out src\Main.java
if errorlevel 1 (
    echo.
    echo Compilation failed. Check that JDK is installed and added to PATH.
    pause
    exit /b 1
)
echo.
echo Starting DPI System...
java -cp out Main
pause
