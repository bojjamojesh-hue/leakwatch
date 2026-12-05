package com.leakwatch.config;

public record MonitorConfig(int durationSeconds, int intervalSeconds, double growthThresholdPercent) {
    public MonitorConfig {
        if (durationSeconds < 1 || intervalSeconds < 1 || growthThresholdPercent <= 0)
            throw new IllegalArgumentException("Duration, interval and threshold must be positive.");
    }

    public static MonitorConfig fromArgs(String[] args) {
        int duration = 60, interval = 1;
        double threshold = 20.0;
        for (String arg : args) {
            if (arg.startsWith("--duration=")) duration = Integer.parseInt(arg.substring(11));
            else if (arg.startsWith("--interval=")) interval = Integer.parseInt(arg.substring(11));
            else if (arg.startsWith("--growth-threshold="))
                threshold = Double.parseDouble(arg.substring(19));
            else throw new IllegalArgumentException("Unknown option: " + arg);
        }
        return new MonitorConfig(duration, interval, threshold);
    }
}
