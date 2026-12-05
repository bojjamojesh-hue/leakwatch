package com.leakwatch.model;

import java.time.Instant;

public record MemorySample(
    Instant timestamp, long heapUsedBytes, long heapCommittedBytes,
    long nonHeapUsedBytes, long gcCollectionCount, long gcCollectionTimeMs,
    boolean growthWarning
) {}
