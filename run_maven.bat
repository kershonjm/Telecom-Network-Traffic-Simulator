@echo off
REM Maven Run Script for Telecom Network Traffic Simulator
REM This script runs the simulator from the Maven-built JAR

echo ============================================
echo  Telecom Network Traffic Simulator (Maven)
echo ============================================
echo.

REM Check if JAR file exists
if not exist "target\telecom-simulator-1.0.0.jar" (
    echo ERROR: JAR file not found!
    echo Please build the project first using build_maven.bat
    echo.
    pause
    exit /b 1
)

REM Run the simulator
java -jar target\telecom-simulator-1.0.0.jar

pause

