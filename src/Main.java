import java.util.Locale;
import java.util.Scanner;
import simulator.Simulator;

/**
 * Console front-end for the Telecom Network Traffic Simulator.
 * Prompts user for parameters (matching the expected format) then runs the simulation.
 */
public class Main {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("===========================================");
        System.out.println(" TELECOM NETWORK TRAFFIC SIMULATOR (v1.0)");
        System.out.println(" Self-Similar Traffic using ON/OFF Sources");
        System.out.println("===========================================\n");

        // Read parameters
        double simTimeMs = readDouble(sc, "Enter total simulation time (in ms): ", 1, Double.POSITIVE_INFINITY);
        int numSources = (int) readDouble(sc, "Enter number of traffic sources: ", 1, 10000);
        double alphaOn = readDouble(sc, "Enter Pareto ON shape parameter (alpha): ", 0.0001, Double.POSITIVE_INFINITY);
        double alphaOff = readDouble(sc, "Enter Pareto OFF shape parameter (alpha): ", 0.0001, Double.POSITIVE_INFINITY);
        double kOn = readDouble(sc, "Enter ON scale parameter (k): ", 1e-9, Double.POSITIVE_INFINITY);
        double kOff = readDouble(sc, "Enter OFF scale parameter (k): ", 1e-9, Double.POSITIVE_INFINITY);

        // Start or quit
        System.out.println("\nType 'start' to run the simulation or 'quit' to exit:");
        while (true) {
            System.out.print("> ");
            String cmd = sc.nextLine().trim();
            if (cmd.equalsIgnoreCase("quit") || cmd.equalsIgnoreCase("q")) {
                System.out.println("Exiting simulator... Goodbye!");
                sc.close();
                return;
            } else if (cmd.equalsIgnoreCase("start")) {
                break;
            } else {
                System.out.println("Unknown command. Type 'start' to run or 'quit' to exit.");
            }
        }

        System.out.println("\nStarting simulation...");

        // Create simulator
        Simulator sim = new Simulator(
                (long) Math.round(simTimeMs),
                numSources,
                alphaOn, kOn,
                alphaOff, kOff,
                100 // packets per second per ON source
        );

        // Dynamic sampling: ensures small simulations still produce valid time-series
        long sampleMs = Math.min(10, (long) Math.max(1, simTimeMs / 20));
        sim.run(sampleMs);

        // Restart or quit
        while (true) {
            System.out.println("\nType 'quit' to exit or 'restart' to run again:");
            System.out.print("> ");
            String cmd = sc.nextLine().trim();
            if (cmd.equalsIgnoreCase("quit") || cmd.equalsIgnoreCase("q")) {
                System.out.println("\nExiting simulator... Goodbye!");
                break;
            } else if (cmd.equalsIgnoreCase("restart")) {
                main(args); // simple full restart
                return;
            } else {
                System.out.println("Unknown command. Type 'restart' or 'quit'.");
            }
        }

        sc.close();
    }

    // Helper for validated numeric input
    private static double readDouble(Scanner sc, String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                double v = Double.parseDouble(line);
                if (v < min || v > max) {
                    System.out.printf("Value must be in range [%.6g, %.6g]. Please try again.%n", min, max);
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }
}
