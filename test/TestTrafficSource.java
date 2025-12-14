import simulator.*;

public class TestTrafficSource {

    public static void main(String[] args) {
        System.out.println("Testing TrafficSource state transitions...");

        // Pareto generators for ON and OFF
        ParetoSampler onGen  = new ParetoSampler(1.5, 0.1, 42L);
        ParetoSampler offGen = new ParetoSampler(1.5, 0.1, 43L);

        // TrafficSource(onGen, offGen, rate)
        TrafficSource source = new TrafficSource(onGen, offGen, 10.0);

        // Test ON duration
        source.setOn(true);
        double onDur = source.sampleOnDurationMs();
        assert onDur > 0 : "ON duration should be positive, got " + onDur;

        // Test OFF duration
        source.setOn(false);
        double offDur = source.sampleOffDurationMs();
        assert offDur > 0 : "OFF duration should be positive, got " + offDur;

        System.out.println("✓ TrafficSource state transition test passed!");
    }
}
