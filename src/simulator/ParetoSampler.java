package simulator;

import java.util.Random;

/**
 * Pareto sampler using inverse CDF.
 * Pareto distribution with shape alpha and scale xm:
 *  F^{-1}(u) = xm / (1 - u)^{1/alpha}
 * We'll return durations in milliseconds (double), but the callers will cast to long.
 */
public class ParetoSampler {
    private final double alpha;
    private final double xm;
    private final Random rng;

    public ParetoSampler(double alpha, double xm, long seed) {
        if (alpha <= 0 || xm <= 0) throw new IllegalArgumentException("alpha and xm must be > 0");
        this.alpha = alpha;
        this.xm = xm;
        this.rng = new Random(seed);
    }

    public ParetoSampler(double alpha, double xm) {
        this(alpha, xm, System.nanoTime());
    }

    public double sample() {
        double u = rng.nextDouble();
        while (u == 1.0) u = rng.nextDouble();
        return xm / Math.pow(1.0 - u, 1.0 / alpha);
    }

    public double getAlpha() { return alpha; }
    public double getXm() { return xm; }
}
