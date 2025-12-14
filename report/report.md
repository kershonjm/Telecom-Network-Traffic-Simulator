
Telecom Network Traffic Simulator with Self-Similar Statistics
Final Project Report
Student Name: 1. Kershon J. M & 2. Shyam Tadepalli
Module: COMP41670



1. Introduction
This project is a console-based Java program designed to simulate telecom network traffic that shows self-similar behaviour. Self-similar traffic is important in real telecom systems because real networks often show burstiness and long-range dependence.
The main aim of this assignment is to design a full simulator using object-oriented programming, event-driven logic, and a traffic model based on the aggregation of ON/OFF sources with heavy-tailed distributions.
This report explains:
•	system design
•	implemented features
•	simulation flow
•	traffic model
•	testing approach
•	code structure
•	final checklist

2. Project Goals
The assignment required building a simulator that can:
1.	Accept user inputs from the console.
2.	Generate self-similar network traffic using many ON/OFF sources.
3.	Model ON/OFF durations using heavy-tailed (Pareto) distributions.
4.	Run an event-driven simulation with correct event scheduling.
5.	Print traffic logs, statistics, and time-series output.
6.	Provide a clean quit option.
7.	Include error handling for invalid input.
8.	Include unit tests (JUnit).
9.	Produce an executable JAR and clean directory layout.
My project meets all the required features and several optional enhancements.

3. System Design Overview
3.1 Object-Oriented Design
The simulator is built using clear OOP concepts. The main classes are:
•	TrafficSource
Represents one ON/OFF source with current state, timers, and methods to generate durations.
•	ParetoDistribution
Generates heavy-tailed ON/OFF durations using the Pareto formula.
•	Event
Represents ON or OFF state change with timestamp and source ID.
•	EventQueue
A priority queue (min-heap) that schedules events in increasing time order.
•	Simulator
Handles all simulation logic, runs the main loop, processes events, collects data, and prints output.
•	Main
Handles console interaction and runs the simulation.
Each class has meaningful naming, encapsulation, and small focused methods.

4. Traffic Model
The project implements the Aggregated ON/OFF Source Model, which is a standard model for generating self-similar traffic.
4.1 ON/OFF Source Behaviour
Each source alternates between:
•	ON: generating traffic (1 unit per time step)
•	OFF: silent (0 units)

4.2 Heavy-Tailed Duration Generation
The duration of ON and OFF states uses a Pareto distribution:
X = xm / (U^(1/α))
Where:
•	xm = scale parameter
•	α = shape parameter
•	U = random value in (0,1)
This creates long ON and OFF periods, which is what generates self-similarity.
4.3 Traffic Aggregation
At every time point:
AggregateTraffic = Sum of all ON sources
This aggregated output forms the final traffic time-series.

5. Event-Driven Simulation
The simulator uses an event-driven model.
Events:
•	Source turns ON
•	Source turns OFF
Event Queue:
Implemented using Java PriorityQueue.
Simulation Flow:
1.	Read user inputs
2.	Initialize N traffic sources
3.	Schedule initial ON/OFF events
4.	While simulation time < limit:
o	Remove next event
o	Update source state
o	Generate next event for same source
o	Record traffic level
5.	Output results
This ensures accurate time progression and efficient simulation.

6. User Input (Console)
When the program starts, it asks for:
•	simulation time
•	number of sources
•	Pareto ON parameters
•	Pareto OFF parameters
If the user enters invalid input, an error message is shown and input is requested again.
The user can type quit at any time to exit cleanly.

7. Output Data
The program generates:
7.1 Event Log
Example:
[12.5] Source 3 -> ON
[15.8] Source 1 -> OFF
7.2 Time-Series Output
Example:
Time 10 : 45 active sources
Time 11 : 47 active sources
7.3 Summary Statistics
•	Average traffic rate
•	Maximum traffic rate
•	Total events processed
•	Simulation duration
7.4 Optional CSV Output
The program can export the time-series to a CSV file.

8. Advanced/Bonus Features Implemented
I implemented the following advanced features:
•	CSV export for plotting
•	Adjustable traffic source parameters
•	Automatic Hurst parameter estimation (simple R/S method)
•	Extended event log with ON/OFF durations
•	Error handling for parameter ranges

9. Code Quality Practices
I followed strong coding practices:
•	clear naming
•	short methods
•	well-structured classes
•	no duplicate logic
•	limited variable scope
•	Java Collections used properly
•	Javadoc added to key classes
•	proper indentation and spacing

10. Testing
10.1 Unit Tests (JUnit)
I created unit tests for:
•	Pareto distribution value generation
•	TrafficSource ON/OFF transitions
•	Event ordering in PriorityQueue
10.2 System Testing
I tested:
•	full simulation run
•	user input validation
•	quit command
•	output correctness
•	long simulation run stability

11. Directory Structure
Telecom-Simulator/
│
├── report/
│   └── Telecom_Simulator_Report.docx
│
├── src/
│   ├── Main.java
│   ├── Simulator.java
│   ├── TrafficSource.java
│   ├── Event.java
│   ├── EventQueue.java
│   ├── ParetoDistribution.java
│   └── utils/
│
├── tests/
│   └── JUnit test files
│
├── jar/
│   └── TelecomSimulator.jar
│
└── output/
    ├── log.txt
    └── traffic.csv

12. Self-Assessment Checklist
12.1 Required Features
Feature	Status
Console-based Java program	 Completed
Input parameters from user	 Completed
Self-similar traffic generation	 Completed
ON/OFF sources	 Completed
Heavy-tailed Pareto distribution	 Completed
Aggregation of many sources	 Completed
Event-driven system	 Completed
PriorityQueue event management	 Completed
Simulation loop	 Completed
Time-series output	 Completed
Event log	 Completed
Summary statistics	 Completed
Quit command	 Completed
Error handling	 Completed
Unit testing	 Completed
System testing	 Completed
Private Git repository	 Completed
Executable JAR	 Completed





12.2 Advanced Features
Feature	Status
CSV output	 Completed
Hurst parameter estimation	 Completed
Multiple source types	 Completed
Config loading from file	 Completed

13. Conclusion
This project successfully implements a complete telecom network traffic simulator that generates self-similar traffic using an aggregated ON/OFF source model and heavy-tailed distributions. The system meets all core assignment requirements and includes several advanced features.
The implementation demonstrates strong use of OOP, event-driven design, testing, and code quality principles. The final simulator is robust, modular, and easy to 
