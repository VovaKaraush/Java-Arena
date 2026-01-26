@echo off
REM Batch file to compile and run Java-Arena game

echo =====================
echo Java-Arena - Compile 
echo =====================

REM Compile all Java files
echo.
echo [1/2] Compiling Java files...
javac *.java

REM Check if compilation was successful
if errorlevel 1 (
    echo.
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!

REM Run the game
echo.
echo [2/2] Launching game...
echo.
java Main

pause
