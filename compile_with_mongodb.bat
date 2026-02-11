@echo off
REM Compile and run with MongoDB driver in classpath
echo Compiling with MongoDB driver...
javac -cp "lib\*" *.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo Starting Blood Donation Application...
    java -cp "lib\*;." Main
) else (
    echo Compilation failed!
    pause
)
