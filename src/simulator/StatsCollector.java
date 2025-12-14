package simulator;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Collects event log entries, samples (time-series), and summary counters.
 */
public class StatsCollector {
    private final List<String> eventLog = new ArrayList<>();
    private final List<long[]> samples = new ArrayList<>(); // [timeMs, activeSources]
    private long totalOnEvents = 0;
    private long totalOffEvents = 0;
    private double peakRate = 0.0;
    private double sumRateTimesSpan = 0.0; // for average (rate * duration)
    private long lastSampleTimeMs = 0;

    public synchronized void logEvent(long timeMs, long sourceId, String type) {
        eventLog.add(String.format("Time: %d ms | Source %d | Event: %s", timeMs, sourceId, type));
        if ("ON".equalsIgnoreCase(type)) totalOnEvents++;
        else if ("OFF".equalsIgnoreCase(type)) totalOffEvents++;
    }

    public synchronized void addSample(long timeMs, int activeSources, double ratePps) {
        samples.add(new long[] { timeMs, activeSources });
        if (ratePps > peakRate) peakRate = ratePps;
        // approximate area for average: integrate piecewise using sample interval
        if (lastSampleTimeMs > 0) {
            long dt = timeMs - lastSampleTimeMs;
            sumRateTimesSpan += ratePps * (dt / 1000.0);
        }
        lastSampleTimeMs = timeMs;
    }

    public synchronized List<String> getEventLog() { return Collections.unmodifiableList(eventLog); }
    public synchronized List<long[]> getSamples() { return Collections.unmodifiableList(samples); }
    public synchronized long getTotalOnEvents() { return totalOnEvents; }
    public synchronized long getTotalOffEvents() { return totalOffEvents; }
    public synchronized double getPeakRate() { return peakRate; }

    /**
     * Average rate over simulation duration seconds.
     * @param simDurationSec simulation duration in seconds
     * @return average rate packets/s
     */
    public double averageRate(double simDurationSec) {
        if (simDurationSec <= 0) return 0.0;
        return sumRateTimesSpan / simDurationSec;
    }

    /** Export samples to CSV. */
    public void exportCsv(String path) throws Exception {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            pw.println("timestamp_ms,active_sources,rate");
            for (long[] s : samples) {
                long t = s[0];
                int active = (int) s[1];
                // approximate rate: active * per-source rate unknown here; caller may produce full CSV if needed.
                pw.printf("%d,%d,%d%n", t, active, 0);
            }
        }
    }
}
