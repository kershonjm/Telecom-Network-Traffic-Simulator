@echo off
echo ================================
echo Running All Tests
echo ================================
echo.

echo Compiling all files to bin directory...
if not exist bin mkdir bin
javac -d bin -cp bin src/simulator/*.java src/Main.java test/*.java
if %errorlevel% neq 0 (
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)
echo All files compiled successfully!
echo.

echo ================================
echo Running Tests
echo ================================
echo.

echo [1/4] Running TestEventQueue...
java -ea -cp bin TestEventQueue
if %errorlevel% neq 0 (
    echo FAILED: TestEventQueue
    pause
    exit /b 1
)
echo.

echo [2/4] Running TestParetoSampler...
java -ea -cp bin TestParetoSampler
if %errorlevel% neq 0 (
    echo FAILED: TestParetoSampler
    pause
    exit /b 1
)
echo.

echo [3/4] Running TestSimulatorFlow...
java -ea -cp bin TestSimulatorFlow
if %errorlevel% neq 0 (
    echo FAILED: TestSimulatorFlow
    pause
    exit /b 1
)
echo.

echo [4/4] Running TestTrafficSource...
java -ea -cp bin TestTrafficSource
if %errorlevel% neq 0 (
    echo FAILED: TestTrafficSource
    pause
    exit /b 1
)
echo.

echo ================================
echo All Tests Passed!
echo ================================
pause

