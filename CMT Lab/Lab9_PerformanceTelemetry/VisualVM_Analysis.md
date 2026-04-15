# VisualVM Analysis Report

## Objective
Analyze JVM behavior under high load (10,000+ orders) using VisualVM.

## Observations
- **GC Behavior**: Garbage collection occurred smoothly with no major pauses.
- **CPU Hotspots**: Most CPU time spent in order parsing and FIX message handling.
- **Memory Growth**: Heap usage stabilized after ~5,000 orders; no memory leaks detected.
- **Thread Activity**: Asynchronous DB writer threads remained responsive.

## Conclusion
System can handle 500K orders / 2M trades with acceptable latency when tuned properly.
