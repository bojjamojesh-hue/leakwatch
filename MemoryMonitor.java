package com.leakwatch.monitor;

import com.leakwatch.detection.GrowthDetector;
import com.leakwatch.model.MemorySample;
import java.lang.management.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class MemoryMonitor {
    public List<MemorySample> collect(int durationSeconds, int intervalSeconds,
                                      GrowthDetector detector) throws InterruptedException {
        List<MemorySample> samples = new ArrayList<>();
        MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
        long end = System.nanoTime() + durationSeconds * 1_000_000_000L;

        while (System.nanoTime() < end) {
            MemoryUsage heap = memoryBean.getHeapMemoryUsage();
            MemoryUsage nonHeap = memoryBean.getNonHeapMemoryUsage();
            long gcCount = 0, gcTime = 0;
            for (GarbageCollectorMXBean gc : ManagementFactory.getGarbageCollectorMXBeans()) {
                if (gc.getCollectionCount() >= 0) gcCount += gc.getCollectionCount();
                if (gc.getCollectionTime() >= 0) gcTime += gc.getCollectionTime();
            }
            boolean warning = detector.check(heap.getUsed());
            MemorySample sample = new MemorySample(Instant.now(), heap.getUsed(),
                heap.getCommitted(), nonHeap.getUsed(), gcCount, gcTime, warning);
            samples.add(sample);
            System.out.printf("%s | heap used: %.2f MB | non-heap: %.2f MB%s%n",
                sample.timestamp(), toMb(sample.heapUsedBytes()), toMb(sample.nonHeapUsedBytes()),
                warning ? " | WARNING: heap growth threshold exceeded" : "");
            Thread.sleep(intervalSeconds * 1000L);
        }
        return samples;
    }

    private static double toMb(long bytes) { return bytes / (1024.0 * 1024.0); }
}
