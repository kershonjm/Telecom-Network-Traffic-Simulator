@echo off
REM Maven Test Script for Telecom Network Traffic Simulator
REM This script runs all tests using Maven

echo ============================================
echo  Maven Test - Telecom Simulator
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

echo Running tests...
call mvn test
if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Some tests failed. Please check the output above.
    pause
    exit /b 1
)

echo.
echo ============================================
echo  All Tests Passed!
echo ============================================
echo.
pause

