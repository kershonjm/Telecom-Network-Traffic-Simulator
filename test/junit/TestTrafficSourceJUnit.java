package junit;

import org.junit.Test;
import static org.junit.Assert.*;
import simulator.TrafficSource;
import simulator.ParetoSampler;

public class TestTrafficSourceJUnit {

    @Test
    public void testTrafficSourceState() {
        ParetoSampler onSampler = new ParetoSampler(1.5, 0.1);
        ParetoSampler offSampler = new ParetoSampler(1.5, 0.1);
        TrafficSource source = new TrafficSource(onSampler, offSampler, 100.0);

        // Initially generic state check
        assertFalse("Source should start OFF by default logic (or handled by simulator)", source.isOn());

        source.setOn(true);
        assertTrue("Source should be ON", source.isOn());

        source.setOn(false);
        assertFalse("Source should be OFF", source.isOn());
    }

    @Test
    public void testDurationSampling() {
        ParetoSampler onSampler = new ParetoSampler(1.5, 10.0); // min 10ms
        ParetoSampler offSampler = new ParetoSampler(1.5, 5.0);  // min 5ms
        TrafficSource source = new TrafficSource(onSampler, offSampler, 100.0);

        long onDur = source.sampleOnDurationMs();
        assertTrue("ON duration should be >= 10ms", onDur >= 10);

        long offDur = source.sampleOffDurationMs();
        assertTrue("OFF duration should be >= 5ms", offDur >= 5);
    }
    
    @Test
    public void testRateProperty() {
        ParetoSampler onSampler = new ParetoSampler(1.5, 0.1);
        ParetoSampler offSampler = new ParetoSampler(1.5, 0.1);
        double rate = 55.5;
        TrafficSource source = new TrafficSource(onSampler, offSampler, rate);
        
        assertEquals("Packets per second should match constructor", rate, source.getPacketsPerSecond(), 0.001);
    }
}
