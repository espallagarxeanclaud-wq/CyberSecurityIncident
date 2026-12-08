import java.util.*;

public class NetworkBenchmark {

    public static void main(String[] args) {
        int[] sizes = {10, 100, 1000, 10000};

        System.out.println("=== MEMBER 1 BENCHMARK: NetworkGraph BFS/DFS ===");
        System.out.println("Input Size | Graph Build (ms) | BFS (ms) | DFS (ms)");
        System.out.println("-----------|------------------|----------|---------");

        for (int n : sizes) {
            int edges = n * 2;

            NetworkGraph graph = new NetworkGraph();
            long buildStart = System.nanoTime();
            for (int i = 0; i < n; i++) {
                graph.addDevice("Device" + i);
            }
            for (int i = 0; i < edges; i++) {
                int a = i % n;
                int b = (i + 1) % n;
                graph.addConnection("Device" + a, "Device" + b);
            }
            long buildEnd = System.nanoTime();
            double buildTime = (buildEnd - buildStart) / 1_000_000.0;

            long bfsStart = System.nanoTime();
            graph.breadthFirstSearch("Device0");
            long bfsEnd = System.nanoTime();
            double bfsTime = (bfsEnd - bfsStart) / 1_000_000.0;

            long dfsStart = System.nanoTime();
            graph.depthFirstSearch("Device0");
            long dfsEnd = System.nanoTime();
            double dfsTime = (dfsEnd - dfsStart) / 1_000_000.0;

            System.out.printf("%-10d | %-16.3f | %-8.3f | %-7.3f%n", n, buildTime, bfsTime, dfsTime);
        }
    }
}
