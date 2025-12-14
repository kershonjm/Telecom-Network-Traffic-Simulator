# Test Suite

This directory contains test files for the Telecom Traffic Simulator.

## Test Files

- **TestEventQueue.java** - Tests the event queue ordering functionality
- **TestParetoSampler.java** - Tests Pareto distribution sampling and validation
- **TestSimulatorFlow.java** - Tests basic simulation execution flow
- **TestTrafficSource.java** - Tests traffic source state transitions

## Running Tests

### Run All Tests (Windows)

```batch
run_all_tests.bat
```

### Run Individual Tests (Windows)

```batch
javac -cp . test/*.java
java -ea -cp ".;test" TestEventQueue
java -ea -cp ".;test" TestParetoSampler
java -ea -cp ".;test" TestSimulatorFlow
java -ea -cp ".;test" TestTrafficSource
```

### Run Individual Tests (Linux/Mac)

```bash
javac -cp . test/*.java
java -ea -cp ".:test" TestEventQueue
java -ea -cp ".:test" TestParetoSampler
java -ea -cp ".:test" TestSimulatorFlow
java -ea -cp ".:test" TestTrafficSource
```

## Notes

- Tests use Java assertions (`-ea` flag enables assertions)
- All tests are standalone and can be run independently
- Tests have been converted from JUnit to plain Java for simplicity (no external dependencies required)
