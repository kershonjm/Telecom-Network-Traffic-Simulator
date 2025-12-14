package simulator;

import java.util.List;

/**
 * Simple R/S Hurst exponent estimator.
 *
 * Note: This is an educational implementation (R/S method) and not optimized for
 * large datasets.
 */
public class HurstEstimator {

    /**
     * Estimate H using R/S for the provided time series y (packets per sample).
     * Returns estimated H.
     */
    public static double estimateRS(double[] y) {
        int n = y.length;
        if (n < 10) return Double.NaN;
        double mean = 0;
        for (double v : y) mean += v;
        mean /= n;

        double[] dev = new double[n];
        for (int i = 0; i < n; ++i) dev[i] = y[i] - mean;

        double[] cum = new double[n];
        cum[0] = dev[0];
        for (int i = 1; i < n; ++i) cum[i] = cum[i - 1] + dev[i];

        double R = maxAbs(cum);
        double S = 0;
        for (double v : dev) S += (v - 0) * (v - 0);
        S = Math.sqrt(S / n);

        if (S == 0) return Double.NaN;
        double rs = R / S;
        // using relation E[R/S] ~ c * n^H => H ~ log(R/S)/log(n)
        return Math.log(rs) / Math.log(n);
    }

    private static double maxAbs(double[] a) {
        double m = 0;
        for (double v : a) {
            m = Math.max(m, Math.abs(v));
        }
        return m;
    }

    public static double estimateFromSamples(List<double[]> samples) {
        if (samples.size() < 10) return Double.NaN;
        double[] vals = new double[samples.size()];
        for (int i = 0; i < samples.size(); ++i) vals[i] = samples.get(i)[1];
        return estimateRS(vals);
    }
}
