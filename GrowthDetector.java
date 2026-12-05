package com.leakwatch.detection;

public class GrowthDetector {
    private final double thresholdPercent;
    private Long baselineBytes;

    public GrowthDetector(double thresholdPercent) {
        this.thresholdPercent = thresholdPercent;
    }

    public boolean check(long heapUsedBytes) {
        if (baselineBytes == null) {
            baselineBytes = Math.max(heapUsedBytes, 1L);
            return false;
        }
        double growth = ((double) heapUsedBytes - baselineBytes) / baselineBytes * 100.0;
        return growth >= thresholdPercent;
    }
}
