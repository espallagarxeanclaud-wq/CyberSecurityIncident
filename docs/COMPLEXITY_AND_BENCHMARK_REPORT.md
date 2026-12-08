# Complexity and Benchmark Report – Alert Management

## 1. Introduction

This report presents the theoretical time and space complexity of the data structures and algorithms implemented in the Alert Management module of the CyberSecurityIncident system.

The analysis focuses on the Alert class, CustomStack, CustomQueue, MinHeap, and GreedyAlertSelector.

## 2. Time Complexity Analysis

| Component / Operation | Time Complexity |
|---|---|
| Alert Getters | O(1) |
| Alert Setters | O(1) |
| Stack Push | O(1) |
| Stack Pop | O(1) |
| Stack Peek | O(1) |
| Queue Enqueue | O(1) |
| Queue Dequeue | O(1) |
| Queue Peek | O(1) |
| MinHeap Insert | O(log n) |
| MinHeap ExtractMin | O(log n) |
| MinHeap Peek | O(1) |
| Greedy Add Alert | O(log n) |
| Greedy Select Next Alert | O(log n) |
| Greedy View Next Alert | O(1) |

Where n represents the number of alerts stored in the data structure.

## 3. Space Complexity Analysis

| Component | Space Complexity |
|---|---|
| Alert | O(1) per alert |
| CustomStack | O(n) |
| CustomQueue | O(n) |
| MinHeap | O(n) |
| GreedyAlertSelector | O(n) |

The data structures use arrays to store alert references. Their memory requirements increase according to their allocated capacity.

## 4. Individual Complexity Discussion

### 4.1 Alert

The Alert class stores individual alert information.

Accessing and updating an existing field takes constant time, O(1).

The space required for one alert object is O(1), assuming a fixed number of fields.

### 4.2 CustomStack

The CustomStack uses an array and follows the LIFO principle.

- Push: O(1)
- Pop: O(1)
- Peek: O(1)
- Display: O(n)
- Space: O(n)

The stack provides constant-time insertion and removal because operations occur at the top position.

### 4.3 CustomQueue

The CustomQueue uses a circular array and follows the FIFO principle.

- Enqueue: O(1)
- Dequeue: O(1)
- Peek: O(1)
- Display: O(n)
- Space: O(n)

The modulo operation allows the queue to reuse available array positions without shifting existing elements.

### 4.4 MinHeap

The MinHeap organizes alerts according to their severity priority.

- Insert: O(log n)
- ExtractMin: O(log n)
- Peek: O(1)
- Display: O(n)
- Space: O(n)

The insertion and extraction operations maintain the heap property by moving elements through the tree levels.

### 4.5 GreedyAlertSelector

The GreedyAlertSelector uses the MinHeap to retrieve the highest-priority alert.

- Add Alert: O(log n)
- Select Next Alert: O(log n)
- View Next Alert: O(1)

Selecting all n alerts one at a time has a total time complexity of O(n log n).

## 5. Benchmark Testing Plan

Benchmark testing will evaluate the actual execution performance of the implemented data structures.

The following operations will be measured:

| Test | Operation |
|---|---|
| Test 1 | Stack insertion and removal |
| Test 2 | Queue insertion and removal |
| Test 3 | MinHeap insertion |
| Test 4 | MinHeap extraction |
| Test 5 | Priority-based alert selection |

### Proposed Input Sizes

- 100 alerts
- 500 alerts
- 1,000 alerts
- 5,000 alerts
- 10,000 alerts

## 6. Benchmark Measurement Method

Java's System.nanoTime() can be used to measure the execution time of each operation.

The measurement process consists of:

1. Prepare the required alert records.
2. Record the starting time.
3. Execute the selected operation.
4. Record the ending time.
5. Calculate the elapsed time.
6. Repeat the test under the same conditions.
7. Compare the collected measurements.

**Elapsed Time = Ending Time - Starting Time**

Multiple trials should be conducted to reduce measurement inconsistencies.

## 7. Benchmark Results

Actual benchmark measurements have not yet been recorded.

| Operation | Input Size | Execution Time |
|---|---:|---|
| Stack Operations | 100 | Pending |
| Stack Operations | 1,000 | Pending |
| Queue Operations | 100 | Pending |
| Queue Operations | 1,000 | Pending |
| MinHeap Insertions | 100 | Pending |
| MinHeap Insertions | 1,000 | Pending |
| MinHeap Extraction | 100 | Pending |
| MinHeap Extraction | 1,000 | Pending |
| Greedy Selection | 100 | Pending |
| Greedy Selection | 1,000 | Pending |

## 8. Performance Discussion

Based on theoretical complexity:

- Stack operations provide constant-time insertion and removal.
- Circular queue operations provide constant-time insertion and removal.
- MinHeap insertion and extraction require logarithmic time.
- Greedy alert selection retrieves the highest-priority available alert through the MinHeap.
- Repeatedly processing all alerts through the selector requires O(n log n) time.

Actual benchmark measurements are required before making conclusions about observed execution performance.

## 9. Conclusion

The Alert Management module uses appropriate data structures and algorithms to organize and prioritize cybersecurity alerts.

The CustomStack and CustomQueue provide efficient record management, while the MinHeap and GreedyAlertSelector support priority-based alert processing.

The theoretical complexity analysis provides an initial understanding of the module's efficiency. Actual benchmark measurements will be added after the implementations have been tested.

**Project:** CyberSecurityIncident  
**Assigned Member:** Member 2  
**Branch:** feature/alert-triage
