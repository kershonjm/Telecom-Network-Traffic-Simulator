package junit;

import org.junit.Test;
import static org.junit.Assert.*;
import simulator.ParetoSampler;

public class TestParetoSamplerJUnit {

    @Test
    public void testParetoDistributionProperties() {
        double alpha = 2.0;
        double xm = 10.0;
        ParetoSampler sampler = new ParetoSampler(alpha, xm, 12345L);

        // Sample a large number of values
        int n = 10000;
        double sum = 0;
        double min = Double.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            double val = sampler.sample();
            sum += val;
            if (val < min) min = val;
            assertTrue("Sampled value should be >= xm", val >= xm);
        }

        // Expected mean for alpha > 1 is (alpha * xm) / (alpha - 1)
        double expectedMean = (alpha * xm) / (alpha - 1.0); // 20.0
        double actualMean = sum / n;

        // Allow some variance, but it should be close
        assertEquals("Mean should be close to expected", expectedMean, actualMean, 1.0);
        
        System.out.println("TestParetoSamplerJUnit passed.");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidParameters() {
        new ParetoSampler(-1, 10);
    }
}
