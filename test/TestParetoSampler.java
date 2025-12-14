import simulator.*;

public class TestParetoSampler {

    public static void main(String[] args) {
        testParetoSamplesPositive();
        testConstructorRejectsInvalid();
        System.out.println("✓ All ParetoSampler tests passed!");
    }

    public static void testParetoSamplesPositive() {
        System.out.println("Testing Pareto samples are positive...");
        ParetoSampler p = new ParetoSampler(1.5, 0.5, 123L);
        for (int i = 0; i < 1000; ++i) {
            double x = p.sample();
            assert x >= 0.5 : "Pareto sample should be >= xm, got " + x;
        }
        System.out.println("✓ Pareto samples positive test passed!");
    }

    public static void testConstructorRejectsInvalid() {
        System.out.println("Testing constructor rejects invalid parameters...");
        
        boolean caught1 = false;
        try {
            new ParetoSampler(0.0, 1.0);
        } catch (IllegalArgumentException e) {
            caught1 = true;
        }
        assert caught1 : "Should throw IllegalArgumentException for alpha=0.0";
        
        boolean caught2 = false;
        try {
            new ParetoSampler(1.0, 0.0);
        } catch (IllegalArgumentException e) {
            caught2 = true;
        }
        assert caught2 : "Should throw IllegalArgumentException for xm=0.0";
        
        System.out.println("✓ Constructor validation test passed!");
    }
}
