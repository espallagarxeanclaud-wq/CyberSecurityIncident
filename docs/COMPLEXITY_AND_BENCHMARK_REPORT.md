# Complexity and Benchmark Report – Incident Management

## 1. Introduction

This report presents the time and space complexity of the data structures and algorithms in the Incident Management module of the CyberSecurityIncident system, and the benchmark results measured on the implemented code.

The module consists of `Incident`, `CustomLinkedList`, `BinarySearchTree`, `SortAlgorithms`, and `SearchAlgorithms`. Incidents are held in an `ArrayList<Incident>` and indexed by incident ID in a `BinarySearchTree`.

## 2. Time Complexity Analysis

| Component / Operation | Time Complexity |
|---|---|
| Incident Field Access / Update | O(1) |
| Linked List Add Event (chronological) | O(n) worst case, O(1) when the event is the earliest |
| Linked List Remove Event | O(n) |
| Linked List Search (`containsEvent`) | O(n) |
| Linked List Display (`toString`) | O(n) |
| BST Insert | O(log n) average, O(n) worst |
| BST Search / Get | O(log n) average, O(n) worst |
| Bubble Sort | O(n²) |
| Selection Sort | O(n²) |
| Insertion Sort | O(n²) average and worst, O(n) best |
| Merge Sort | O(n log n) |
| Quick Sort | O(n log n) average, O(n²) worst |
| Sequential Search | O(n) |
| Iterative Binary Search | O(log n) |
| Recursive Binary Search | O(log n) |

Here n is the number of incidents (or timeline events for the linked list). Incidents are sorted by severity, highest first. Binary search is applied to a list sorted by incident ID.

## 3. Space Complexity Analysis

| Component | Space Complexity |
|---|---|
| Incident | O(1) per incident, plus its timeline |
| CustomLinkedList | O(n) |
| BinarySearchTree | O(n) |
| Bubble, Selection, Insertion Sort | O(1) extra |
| Merge Sort | O(n) extra (temporary lists in each merge) |
| Quick Sort | O(log n) extra on average (recursion), O(n) worst |
| Sequential / Iterative Binary Search | O(1) |
| Recursive Binary Search | O(log n) (recursion) |

## 4. Benchmark Method

- **Timer:** `System.nanoTime()`.
- **Warm-up and trials:** 5 warm-up runs, then 11 timed trials per operation. The median is reported.
- **Input sizes:** 100, 500, and 1,000 incidents, generated with fixed random seeds.
- **Linked list:** Events are inserted with ascending dates (worst case), then removed from last to first.
- **BST:** Insertion is measured with shuffled IDs and with IDs in sorted order.
- **Sorting:** All five algorithms sort by severity, highest first.
- **Searching:** Every ID is searched once, and the total time is divided by n. Binary search runs on a list sorted by ID.
- **Test environment:** Windows 11, Java 25.0.2, 12th Gen Intel Core i5-12450H (2.00 GHz), 16 GB RAM.

## 5. Benchmark Results

Table 1: Linked list and BST (total ms for n operations)

| n | LL Insert | LL Remove | BST Insert (random) | BST Insert (sorted) |
|---:|---:|---:|---:|---:|
| 100 | 0.127 | 0.616 | 0.601 | 0.340 |
| 500 | 1.953 | 0.580 | 0.414 | 2.153 |
| 1000 | 12.964 | 2.558 | 0.351 | 8.624 |

Table 2: Sorting by severity (ms)

| n | Bubble | Selection | Insertion | Merge | Quick |
|---:|---:|---:|---:|---:|---:|
| 100 | 0.762 | 0.575 | 0.294 | 0.308 | 0.179 |
| 500 | 0.998 | 0.663 | 0.582 | 0.503 | 0.430 |
| 1000 | 2.173 | 1.059 | 0.642 | 3.542 | 0.171 |

Table 3: Searching by incident ID (average ns per search)

| n | Sequential | Iterative Binary | Recursive Binary | BST Search |
|---:|---:|---:|---:|---:|
| 100 | 7233.6 | 1403.6 | 1605.5 | 615.0 |
| 500 | 3552.9 | 391.0 | 319.0 | 438.2 |
| 1000 | 4035.1 | 189.6 | 210.3 | 216.1 |

## 6. Performance Discussion

**Consistent with the theory**
- Linked list insertion rose from 0.127 ms at n = 100 to 12.964 ms at n = 1,000, about 100x for a 10x larger input. This matches the O(n) cost per insertion when every event goes to the end of the list.
- BST insertion in sorted ID order rose from 0.340 ms to 8.624 ms (about 25x), while random-order insertion stayed at 0.35–0.60 ms. At n = 1,000, sorted insertion was about 25x slower than random insertion (8.624 ms vs 0.351 ms). Sorted input turns the tree into a chain, as predicted for the O(n) worst case.
- Binary search (iterative and recursive) and BST search took 190–216 ns per search at n = 1,000, compared with 4,035 ns for sequential search.

**Not clearly visible in the results**
- The sorting times do not show the expected gap between O(n²) and O(n log n) algorithms. Bubble sort grew only about 2.9x from n = 100 to n = 1,000 (0.762 to 2.173 ms), where roughly 100x is expected for a quadratic algorithm.
- Merge sort (3.542 ms) was slower than the O(n²) sorts at n = 1,000, and quick sort at n = 1,000 (0.171 ms) was faster than at n = 100.
- Sequential search per-search time did not grow with n (7,233.6 ns at n = 100, 4,035.1 ns at n = 1,000).

These results come from a single run on one machine. At sizes of 1,000 or fewer, most operations take under a few milliseconds, which is small enough for JIT compilation and garbage collection to distort the timings. They therefore cannot confirm or disprove the asymptotic complexity of the sorting and sequential search algorithms. Larger input sizes would be needed to see those differences.

## 7. Conclusion

The benchmark confirms the main cost patterns for the linked list (growing cost per insertion), BST (sorted insertion degrades the tree) and binary/BST search (much faster than sequential search at n = 1,000). The sorting and sequential search results at 100–1,000 incidents are too small and noisy to show their theoretical complexity.

**Project:** CyberSecurityIncident  
**Assigned Member:** Member 3  
**Branch:** feature/incident-search-sort
