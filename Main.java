package com.leakwatch;

import com.leakwatch.config.MonitorConfig;
import com.leakwatch.detection.GrowthDetector;
import com.leakwatch.model.MemorySample;
import com.leakwatch.monitor.MemoryMonitor;
import com.leakwatch.report.CsvReportWriter;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        MonitorConfig config = MonitorConfig.fromArgs(args);
        MemoryMonitor monitor = new MemoryMonitor();
        GrowthDetector detector = new GrowthDetector(config.growthThresholdPercent());

        System.out.printf("LeakWatch monitoring this JVM for %d seconds...%n", config.durationSeconds());
        List<MemorySample> samples = monitor.collect(config.durationSeconds(), config.intervalSeconds(), detector);
        Path report = Path.of("leakwatch-report.csv");
        new CsvReportWriter().write(samples, report);
        System.out.println("Report saved to: " + report.toAbsolutePath());
        System.out.println("Note: growth warnings are indicators for investigation, not proof of a leak.");
    }
}
