@echo off
REM Compile all Java files in the current directory
echo Compiling all Java files...
javac *.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo Starting Blood Donation Application...
    java Main
) else (
    echo Compilation failed!
    pause
)
