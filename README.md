# LeakWatch — Memory Leak Detection & Analysis for Java

LeakWatch is a Java/JVM memory-monitoring starter project. It samples heap and non-heap usage, records garbage-collection activity, flags sustained heap growth, and exports a CSV report.

> **Project status:** MVP/starter implementation. This version monitors the JVM in which LeakWatch runs. Remote JVM attachment, heap-dump analysis, retained-object paths, JFR integration, and a visual dashboard are planned extensions—not implemented yet.

## Features
- Heap and non-heap memory sampling through `MemoryMXBean`
- Garbage-collection count/time tracking through `GarbageCollectorMXBean`
- Configurable sampling interval and growth threshold
- Simple sustained-growth warning
- CSV report export
- Demo workload for observing memory usage

## Requirements
- JDK 17+
- Maven 3.8+

## Run
```bash
mvn clean package
java -jar target/leakwatch-1.0.0.jar
```

The program samples its own JVM for 60 seconds by default and writes `leakwatch-report.csv` in the current directory.

## Configuration
```bash
java -jar target/leakwatch-1.0.0.jar --duration=120 --interval=2 --growth-threshold=15
```
- `duration`: monitoring duration in seconds
- `interval`: sampling interval in seconds
- `growth-threshold`: percentage growth from the first heap sample that triggers a warning

## Project structure
```text
src/main/java/com/leakwatch/
  Main.java
  config/MonitorConfig.java
  monitor/MemoryMonitor.java
  model/MemorySample.java
  detection/GrowthDetector.java
  report/CsvReportWriter.java
```

## How it works
1. Read heap/non-heap metrics from JVM management beans.
2. Record GC collection count and collection time.
3. Compare current heap usage with the initial sample.
4. Flag sustained growth above the configured threshold.
5. Export all samples to CSV for later inspection.

## Important limitation
A rising heap alone does **not** prove a memory leak. Garbage collection, workload, and normal caching can affect memory usage. Treat warnings as investigation signals, not proof. This MVP does not yet identify retained classes or paths to GC roots.

## Roadmap
- [ ] Remote JVM monitoring over secured JMX
- [ ] Java Flight Recorder event ingestion
- [ ] HPROF heap-dump analysis
- [ ] Retained-object and GC-root path analysis
- [ ] Desktop/web dashboard and charts
- [ ] Baselines and more robust anomaly detection
- [ ] Automated tests and CI workflow

## Technology
Java 17, Maven, JVM Management API (JMX/MXBeans), GitHub.

## Contributors
- Bairapaka Swathi
- Bojja Mojesh
- Gopu Ashwanth
- Chintha Vishal

## License
This project is provided for educational use. Add a license before accepting external contributions or redistributing it.
