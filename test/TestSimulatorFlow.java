import simulator.*;

public class TestSimulatorFlow {

    public static void main(String[] args) {
        System.out.println("Testing basic simulation run...");

        // minimal valid parameters
        long simTimeMs = 50;
        int numSources = 2;
        double alphaOn = 2.0;
        double kOn = 1.0;
        double alphaOff = 2.0;
        double kOff = 1.0;
        int ratePerSource = 100;

        Simulator sim = new Simulator(
                simTimeMs,
                numSources,
                alphaOn, kOn,
                alphaOff, kOff,
                ratePerSource
        );

        // sample every 10ms so output always includes something
        long sampleIntervalMs = 10;

        // should not throw any exception
        sim.run(sampleIntervalMs);

        System.out.println("✓ Basic simulation test passed!");
    }
}
