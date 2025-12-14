package simulator;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Represents an ON/OFF source.
 * Each source has:
 *  - id
 *  - isOn state
 *  - Pareto samplers for ON and OFF durations (in milliseconds)
 *  - packetsPerSecond rate when ON (for aggregated rate calculation)
 */
public class TrafficSource {
    private static final AtomicLong IDGEN = new AtomicLong(1);

    private final long id;
    private boolean isOn = false;
    private final ParetoSampler onSampler;
    private final ParetoSampler offSampler;
    private final double packetsPerSecond;

    public TrafficSource(ParetoSampler onSampler, ParetoSampler offSampler, double packetsPerSecond) {
        this.id = IDGEN.getAndIncrement();
        this.onSampler = onSampler;
        this.offSampler = offSampler;
        this.packetsPerSecond = packetsPerSecond;
    }

    public long getId() { return id; }
    public boolean isOn() { return isOn; }
    public void setOn(boolean v) { this.isOn = v; }

    /** Sample next ON duration in ms (rounded up). */
    public long sampleOnDurationMs() {
        double s = onSampler.sample();
        if (s < 1.0) s = 1.0;
        return Math.round(s);
    }

    /** Sample next OFF duration in ms (rounded up). */
    public long sampleOffDurationMs() {
        double s = offSampler.sample();
        if (s < 1.0) s = 1.0;
        return Math.round(s);
    }

    public double getPacketsPerSecond() { return packetsPerSecond; }

    @Override
    public String toString() {
        return String.format("Source %d | ON=%s | rate=%.2fpps", id, isOn, packetsPerSecond);
    }
}
