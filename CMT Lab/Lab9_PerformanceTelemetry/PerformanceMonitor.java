import java.util.ArrayList;
import java.util.List;

public class PerformanceMonitor {
    private List<Long> latencies = new ArrayList<>();

    public void recordLatency(long startTime, long endTime) {
        long latency = endTime - startTime;
        latencies.add(latency);
    }

    public void printStats() {
        if (latencies.isEmpty()) {
            System.out.println("No latency data recorded.");
            return;
        }

        long total = 0;
        for (long l : latencies) {
            total += l;
        }
        double avg = total / (double) latencies.size();

        System.out.println("Performance Stats:");
        System.out.println("Total Orders: " + latencies.size());
        System.out.println("Average Latency (ns): " + avg);
    }

    public static void main(String[] args) {
        PerformanceMonitor monitor = new PerformanceMonitor();

        // Simulate 10,000 orders
        for (int i = 0; i < 10000; i++) {
            long start = System.nanoTime();
            // Simulated order processing
            try { Thread.sleep(0, 500000); } catch (InterruptedException e) {}
            long end = System.nanoTime();
            monitor.recordLatency(start, end);
        }

        monitor.printStats();
    }
}

