@echo off
echo ================================
echo Running JUnit Tests
echo ================================
echo.

if not exist lib\junit-4.13.2.jar (
    echo ERROR: JUnit 4.13.2 jar not found in lib/
    echo Please download junit-4.13.2.jar and hamcrest-core-1.3.jar
    echo and place them in the 'lib' directory.
    pause
    exit /b 1
)

echo Compiling Unit Tests...
if not exist bin mkdir bin
javac -d bin -cp "lib/*;src" src/simulator/*.java test/junit/*.java
if %errorlevel% neq 0 (
    echo Compilation Failed!
    pause
    exit /b 1
)

echo Running Tests...
java -cp "bin;lib/*" org.junit.runner.JUnitCore junit.TestParetoSamplerJUnit junit.TestTrafficSourceJUnit junit.TestEventQueueJUnit

pause
