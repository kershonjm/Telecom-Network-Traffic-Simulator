@echo off
echo ================================
echo Building Telecom Simulator
echo ================================

if not exist "bin" mkdir "bin"

echo Compiling sources...
javac -d bin src/*.java src/simulator/*.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    exit /b %errorlevel%
)

echo Build successful!
echo Running application...
echo.
java -cp bin Main
