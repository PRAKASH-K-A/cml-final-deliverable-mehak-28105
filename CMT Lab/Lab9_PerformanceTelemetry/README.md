# Lab 9: Performance Engineering and Telemetry

## Objective
Measure latency and throughput of the trading system, ensuring it can handle 500K orders and 2M trades.

## Steps Completed
- Implemented `PerformanceMonitor.java` to record tick-to-trade latency with nano-precision.
- Ran 10,000-order simulation without crashes.
- Generated average latency stats per 1000 orders.
- Conducted VisualVM analysis for GC, CPU hotspots, and memory growth.

## Validation
1. Compile and run `PerformanceMonitor.java`.
2. Observe latency stats printed in console.
3. Attach VisualVM to JVM → monitor GC, CPU, and memory.
4. Confirm system remains stable under stress.

