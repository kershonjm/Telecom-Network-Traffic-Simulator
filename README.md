# Telecom Network Traffic Simulator with Self-Similar Statistics

A console-based Java application simulating self-similar network traffic using aggregated ON/OFF sources with Pareto-distributed durations.

## Project Structure

- `src/`: Source code (Main application and simulator logic).
- `test/`: Test files.
  - `junit/`: JUnit test cases (Unit Tests).
  - `*.java`: System/Integration tests.
- `lib/`: External libraries (for legacy build scripts).
- `bin/`: Compiled output directory (for legacy build scripts).
- `target/`: Maven build output directory.
- `pom.xml`: Maven project configuration.

## Features

- **Traffic Generation**: Aggregates multiple ON/OFF sources.
- **Self-Similarity**: Uses Pareto distribution for ON/OFF periods to mimic heavy-tailed traffic.
- **Event-Driven**: Uses a PriorityQueue to manage simulation events.
- **Statistics**: Calculates average rate, peak rate, and event counts.

## How to Run

### Prerequisites

- Java Development Kit (JDK) 8 or higher.
- Apache Maven 3.6 or higher (for Maven build).

### Option 1: Using Maven (Recommended)

#### Build the Project

Double-click `build_maven.bat` or run from command line:

```cmd
build_maven.bat
```

This will create an executable JAR at `target/telecom-simulator-1.0.0.jar`.

#### Run the Simulator

Double-click `run_maven.bat` or run from command line:

```cmd
run_maven.bat
```

Or run directly:

```cmd
java -jar telecom-simulator-1.0.0.jar
```

Follow the on-screen prompts to enter simulation parameters.
Type `start` to begin the simulation.

### Option 2: Using Legacy Build Scripts

#### Running the Simulator

Double-click `run_sample.bat` or run from command line:

```cmd
run_sample.bat
```

Follow the on-screen prompts to enter simulation parameters.
Type `start` to begin the simulation.

### Running Tests

#### Option 1: Using Maven (Recommended)

Maven automatically downloads JUnit dependencies and runs all tests:

```cmd
test_maven.bat
```

Or directly:

```cmd
mvn test
```

#### Option 2: Using Legacy Build Scripts

##### 1. System Tests (No external dependencies)

Verifies the simulation flow and components using built-in assertions.

```cmd
run_system_tests.bat
```

##### 2. Unit Tests (Requires JUnit)

Verifies individual class logic (ParetoSampler, TrafficSource, EventQueue).
**Note**: You must download [junit-4.13.2.jar](https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar) and [hamcrest-core-1.3.jar](https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar) and place them in the `lib/` folder.

```cmd
run_unit_tests.bat
```

## Maven Commands

- **Clean build**: `mvn clean`
- **Compile**: `mvn compile`
- **Run tests**: `mvn test`
- **Package JAR**: `mvn package`
- **Clean and package**: `mvn clean package`

## Compilation (Manual - Legacy)

To compile manually:

```cmd
mkdir bin
javac -d bin src/Main.java src/simulator/*.java
```

To run manually:

```cmd
java -cp bin Main
```
