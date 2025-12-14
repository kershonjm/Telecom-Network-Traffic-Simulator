@echo off
REM Maven Build Script for Telecom Network Traffic Simulator
REM This script compiles the project and creates a JAR file

echo ============================================
echo  Maven Build - Telecom Simulator
echo ============================================
echo.

REM Check if Maven is installed
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven from https://maven.apache.org/download.cgi
    echo and add it to your PATH environment variable
    pause
    exit /b 1
)

echo Cleaning previous build...
call mvn clean
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Maven clean failed
    pause
    exit /b 1
)

echo.
echo Compiling and packaging project...
call mvn package
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Maven build failed
    pause
    exit /b 1
)

echo.
echo Copying JAR to root directory...
copy target\telecom-simulator-1.0.0.jar telecom-simulator-1.0.0.jar >nul
if %ERRORLEVEL% NEQ 0 (
    echo WARNING: Failed to copy JAR to root directory
)

echo.
echo ============================================
echo  Build Successful!
echo ============================================
echo.
echo JAR files created:
echo   - target\telecom-simulator-1.0.0.jar
echo   - telecom-simulator-1.0.0.jar (root directory)
echo.
echo To run the simulator:
echo   java -jar telecom-simulator-1.0.0.jar
echo.
echo Or use the run_maven.bat script
echo.
pause

