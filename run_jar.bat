@echo off
REM Direct JAR Runner - No Maven Required
REM This script runs the pre-built JAR file directly

echo ============================================
echo  Telecom Network Traffic Simulator
echo  Running from JAR file
echo ============================================
echo.

REM Check if JAR file exists in root directory first
if exist "telecom-simulator-1.0.0.jar" (
    set JAR_PATH=telecom-simulator-1.0.0.jar
    echo Found JAR in root directory
) else if exist "target\telecom-simulator-1.0.0.jar" (
    set JAR_PATH=target\telecom-simulator-1.0.0.jar
    echo Found JAR in target directory
) else (
    echo ERROR: JAR file not found!
    echo Searched in:
    echo   - telecom-simulator-1.0.0.jar (root directory)
    echo   - target\telecom-simulator-1.0.0.jar
    echo.
    echo Please build the project first:
    echo   1. If you have Maven: Run build_maven.bat
    echo   2. If you don't have Maven: Ask for a pre-built JAR
    echo.
    pause
    exit /b 1
)

REM Check if Java is installed
where java >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java from https://www.oracle.com/java/technologies/downloads/
    echo or https://adoptium.net/
    pause
    exit /b 1
)

REM Display Java version
echo Using Java version:
java -version
echo.

REM Run the JAR
echo Starting simulator...
echo Using: %JAR_PATH%
echo.
java -jar %JAR_PATH%

pause

