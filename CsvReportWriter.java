package com.leakwatch.report;

import com.leakwatch.model.MemorySample;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CsvReportWriter {
    public void write(List<MemorySample> samples, Path path) throws IOException {
        StringBuilder csv = new StringBuilder(
            "timestamp,heap_used_bytes,heap_committed_bytes,non_heap_used_bytes,gc_count,gc_time_ms,growth_warning\n");
        for (MemorySample s : samples) {
            csv.append(s.timestamp()).append(',')
               .append(s.heapUsedBytes()).append(',')
               .append(s.heapCommittedBytes()).append(',')
               .append(s.nonHeapUsedBytes()).append(',')
               .append(s.gcCollectionCount()).append(',')
               .append(s.gcCollectionTimeMs()).append(',')
               .append(s.growthWarning()).append('\n');
        }
        Files.writeString(path, csv.toString());
    }
}
