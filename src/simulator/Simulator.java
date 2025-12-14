package simulator;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Event-driven simulator aggregating multiple ON/OFF sources.
 *
 * - simulationTimeMs: total duration in ms
 * - sampleIntervalMs: sampling interval in ms
 *
 * This class schedules initial transitions for each source and sampling events,
 * then processes events in increasing time order.
 */
public class Simulator {
    private final long simulationTimeMs;
    private final int numSources;
    private final ParetoSampler onSampler;
    private final ParetoSampler offSampler;
    private final double perSourcePps; // packets per second when source is ON

    private final EventQueue queue = new EventQueue();
    private final List<TrafficSource> sources = new ArrayList<>();
    private final StatsCollector stats = new StatsCollector();

    public Simulator(long simulationTimeMs,
                     int numSources,
                     double alphaOn, double kOn,
                     double alphaOff, double kOff,
                     double perSourcePps) {

        this.simulationTimeMs = simulationTimeMs;
        this.numSources = numSources;
        this.onSampler = new ParetoSampler(alphaOn, kOn);
        this.offSampler = new ParetoSampler(alphaOff, kOff);
        this.perSourcePps = perSourcePps;

        // create sources and schedule first transitions (we'll start all in OFF; schedule OFF->ON)
        for (int i = 0; i < numSources; i++) {
            TrafficSource s = new TrafficSource(onSampler, offSampler, perSourcePps);
            sources.add(s);
            // schedule initial ON after a sampled OFF duration (so they start OFF)
            long initialOff = s.sampleOffDurationMs();
            long t = initialOff; // ms
            final TrafficSource fs = s;
            queue.add(new Event(t, EventType.SOURCE_ON, () -> handleSourceOn(fs, t), "src:" + fs.getId()));
        }
    }

    /**
     * Run simulation and produce output. This will print:
     *  - event log
     *  - time-series at sampleIntervalMs
     *  - summary stats
     */
    public void run(long sampleIntervalMs) {
        // schedule sampling events at 0, sampleInterval, ... <= simulationTimeMs
        for (long t = 0; t <= simulationTimeMs; t += sampleIntervalMs) {
            final long tt = t;
            queue.add(new Event(tt, EventType.SAMPLE, () -> handleSample(tt), "sample"));
        }

        // process events
        while (!queue.isEmpty()) {
            Event e = queue.poll();
            if (e == null) break;
            long t = e.getTimeMs();
            if (t > simulationTimeMs) break;
            // execute event
            e.execute();
        }

        // After processing, print results in expected format:
        printEventLog();
        printTimeSeries();
        printSummary(sampleIntervalMs);
    }

    // When a source turns ON at time t:
    private void handleSourceOn(TrafficSource s, long t) {
        s.setOn(true);
        stats.logEvent(t, s.getId(), "ON");
        // schedule OFF after ON duration
        long onDur = s.sampleOnDurationMs();
        long offTime = t + onDur;
        final TrafficSource fs = s;
        queue.add(new Event(offTime, EventType.SOURCE_OFF, () -> handleSourceOff(fs, offTime), "src:" + fs.getId()));
    }

    // When a source turns OFF at time t:
    private void handleSourceOff(TrafficSource s, long t) {
        s.setOn(false);
        stats.logEvent(t, s.getId(), "OFF");
        // schedule next ON after OFF duration
        long offDur = s.sampleOffDurationMs();
        long onTime = t + offDur;
        final TrafficSource fs = s;
        queue.add(new Event(onTime, EventType.SOURCE_ON, () -> handleSourceOn(fs, onTime), "src:" + fs.getId()));
    }

    // Handle sampling: count active sources, compute rate, record sample
    private void handleSample(long timeMs) {
        int active = 0;
        for (TrafficSource s : sources) if (s.isOn()) active++;
        double rate = active * perSourcePps; // packets per second
        stats.addSample(timeMs, active, rate);
    }

    private void printEventLog() {
        System.out.println("\n----------------- EVENT LOG -----------------");
        for (String line : stats.getEventLog()) {
            System.out.println(line);
        }
        System.out.println("----------------------------------------------");
    }

    private void printTimeSeries() {
        System.out.println("\n------------- TRAFFIC RATE (every 100 ms) ---------------");
        for (long[] s : stats.getSamples()) {
            long t = s[0];
            int active = (int)s[1];
            double rate = active * perSourcePps;
            System.out.printf("Time %d ms%s: Active sources = %d   | Rate = %.0f packets/s%n",
                              t, t < 1000 ? "   " : t < 10000 ? "  " : " ", active, rate);
        }
        System.out.println("----------------------------------------------------------");
    }

    private void printSummary(long sampleIntervalMs) {
        System.out.println("\n================ SUMMARY STATISTICS ================");
        System.out.printf("Total Simulation Time       : %d ms%n", simulationTimeMs);
        System.out.printf("Number of Sources           : %d%n%n", numSources);

        double simSec = simulationTimeMs / 1000.0;
        double avgRate = stats.averageRate(simSec);
        System.out.printf("Average Traffic Rate        : %.1f packets/s%n", avgRate);
        System.out.printf("Peak Traffic Rate           : %.0f packets/s%n", stats.getPeakRate());
        System.out.printf("Minimum Traffic Rate        : %d packets/s%n%n", computeMinRate());

        System.out.printf("Total ON Events             : %d%n", stats.getTotalOnEvents());
        System.out.printf("Total OFF Events            : %d%n%n", stats.getTotalOffEvents());

        System.out.printf("Self-Similarity Model       : Aggregated ON/OFF with Pareto(alpha_on=%.3f, alpha_off=%.3f)%n",
                          onSampler.getAlpha(), offSampler.getAlpha());
        System.out.println("====================================================");
    }

    private int computeMinRate() {
        int minActive = Integer.MAX_VALUE;
        for (long[] s : stats.getSamples()) {
            int a = (int)s[1];
            if (a < minActive) minActive = a;
        }
        if (minActive == Integer.MAX_VALUE) minActive = 0;
        return minActive * (int)Math.round(perSourcePps);
    }

    /** Export CSV (timestamp_ms,active_sources,rate) */
    public void exportCsv(String path) throws Exception {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            pw.println("timestamp_ms,active_sources,rate");
            for (long[] s : stats.getSamples()) {
                long t = s[0];
                int active = (int)s[1];
                double rate = active * perSourcePps;
                pw.printf("%d,%d,%.0f%n", t, active, rate);
            }
        }
    }
}
