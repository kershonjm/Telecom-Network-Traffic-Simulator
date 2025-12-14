@echo off
REM Quick Run Script - Telecom Network Traffic Simulator
REM This script runs the simulator from the JAR in the root directory

echo ============================================
echo  Telecom Network Traffic Simulator
echo ============================================
echo.

REM Check if JAR file exists
if not exist "telecom-simulator-1.0.0.jar" (
    echo ERROR: JAR file not found!
    echo.
    echo Please build the project first using build_maven.bat
    echo.
    pause
    exit /b 1
)

REM Run the simulator
java -jar telecom-simulator-1.0.0.jar

pause

