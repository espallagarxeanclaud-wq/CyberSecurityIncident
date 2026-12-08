# Member 1 — Complexity and Benchmark Report

## Cybersecurity Incident Management System

**Scope:** `Device.java`, `NetworkGraph.java`, `NetworkGraphTest.java`  
**Data Structures:** Graph (adjacency list), Queue (BFS), Deque/Stack (DFS)  
**Algorithms:** Breadth-First Search (BFS), Depth-First Search (DFS)

---

## 1. Overview

This report analyzes the time and space complexity of BFS and DFS in the `NetworkGraph` class and presents benchmark results across four input sizes.

The network is modeled as an **undirected graph** using an **adjacency list** (`Map<String, List<String>>`).

---

## 2. Data Structures and Algorithms

| Algorithm | Data Structure | Time Complexity | Space Complexity | Purpose |
|---|---|---:|---:|---|
| BFS | Queue (`LinkedList`) | O(V + E) | O(V) | Finds all devices reachable from a compromised device |
| DFS | Stack (`ArrayDeque`) | O(V + E) | O(V) | Finds possible attack paths through the network |

The graph uses an adjacency list, which requires O(V + E) space. This is more efficient than an adjacency matrix for a sparse network because it only stores connections that actually exist.

DFS was implemented iteratively using a `Deque` stack to avoid a `StackOverflowError` when traversing large graphs.

---

## 3. Complexity Analysis

### Why BFS and DFS are O(V + E)

1. Each device is visited at most once, contributing O(V).
2. Each connection is checked at most once, contributing O(E).
3. Therefore, the total time complexity is O(V) + O(E) = O(V + E).

The visited map ensures that each device is processed only once, preventing infinite loops in graphs that contain cycles.

---

## 4. Benchmark Setup

- **OS:** Windows 11
- **Java Version:** Java 25.0.2
- **CPU:** 12th Gen Intel Core i5-12450H (2.00 GHz)
- **RAM:** 16 GB

The benchmark program creates graphs of increasing size and measures the time to build the graph, run BFS, and run DFS using `System.nanoTime()`. Results are reported in milliseconds.

| Input Size | Devices (V) | Connections (E) |
|---|---:|---:|
| Small | 10 | 20 |
| Medium | 100 | 200 |
| Large | 1,000 | 2,000 |
| Very large | 10,000 | 20,000 |

---

## 5. Benchmark Results

```text
=== MEMBER 1 BENCHMARK: NetworkGraph BFS/DFS ===
Input Size | Graph Build (ms) | BFS (ms) | DFS (ms)
-----------|------------------|----------|---------
10         | 10.112           | 0.547    | 0.130
100        | 2.147            | 0.465    | 0.546
1000       | 10.764           | 5.789    | 4.084
10000      | 37.496           | 16.111   | 21.011
```

### Interpretation

- Increasing the input from 1,000 to 10,000 devices, a 10x increase, increased BFS time by 2.78x.
- Increasing the input from 1,000 to 10,000 devices, a 10x increase, increased DFS time by 5.14x.
- The results are consistent with O(V + E) time complexity because the traversal time grows much more slowly than the input size.
- The first graph-build result is higher because of JVM warm-up and JIT compilation.

---

## 6. Validation and Testing

`NetworkGraphTest.java` validates the following:

| Test Case | Expected Result |
|---|---|
| Register a valid device | Device is added successfully |
| Register a device with an empty ID | Error: invalid ID |
| Register a device with a null ID | Error: invalid ID |
| Connect two valid devices | Connection is added |
| Connect a device to itself | Error: self-connection is not allowed |
| Connect an unknown device | Error: device not found |
| Run BFS from a valid device | Correct traversal order |
| Run BFS from an unknown device | Error: device not found |
| Run DFS from a valid device | Correct traversal order |

## 7. Conclusion

The `NetworkGraph` module uses an adjacency list with BFS and DFS for network traversal. Both algorithms have O(V + E) time complexity and O(V) space complexity.

The benchmark results confirm that BFS and DFS scale efficiently as the number of devices and connections increases. The iterative DFS implementation prevents stack overflow errors on large graphs.
