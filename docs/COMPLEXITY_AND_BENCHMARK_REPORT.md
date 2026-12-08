# Complexity and Benchmark Report – Alert Management

## 1. Introduction

This report presents the theoretical time and space complexity of the data structures and algorithms implemented in the Alert Management module of the CyberSecurityIncident system.

The analysis focuses on the Alert class, CustomStack, CustomQueue, MinHeap, and GreedyAlertSelector.

## 2. Time Complexity Analysis

| Component / Operation | Time Complexity |
|---|---|
Incident Field Access | O(1) |
Incident Field Update | O(1) |
Linked List Add Event (Chronological) | O(n) |
Linked List Remove | O(n) |
Linked List Search | O(n) |
Linked List Display | O(n) |
BST Insert | O(log n) average, O(n) worst |
BST Search | O(log n) average, O(n) worst |
BST Delete | O(log n) average, O(n) worst |
BST In-Order Traversal | O(n) |
Bubble Sort | O(n²) average and worst |
Selection Sort | O(n²) average and worst |
Insertion Sort | O(n²) average and worst |
Merge Sort | O(n log n) |
Quick Sort | O(n log n) average, O(n²) worst |
Sequential Search | O(n)
Iterative Binary Search | O(log n)
Recursive Binary Search | O(log n)

Where n represents the number of alerts stored in the data structure.

## 3. Space Complexity Analysis

| Component | Space Complexity |
|---|---|
Incident O(1) per incident
CustomLinkedList | O(n) |
BinarySearchTree | O(n) |
SortAlgorithms | Depends on the sorting algorithm |
SearchAlgorithms | O(1) iterative, O(log n) recursive |

The data structures use arrays to store alert references. Their memory requirements increase according to their allocated capacity.

## 4. Individual Complexity Discussion

### 4.1 Incident

The Incident class stores individual incident information, including incident ID, title, status, severity, assigned analyst, and timeline.

- Field Access: O(1)
- Field Update: O(1)
- Space: O(1) per incident

Accessing and updating individual fields takes constant time because the class stores a fixed number of attributes.

### 4.2 CustomLinkedList

The CustomLinkedList uses a singly linked list to store incident timeline events in chronological order.

- Add Event: O(n)
- Remove: O(n)
- Search: O(n)
- Display: O(n)
- Space: O(n)

Adding an event requires traversing the list to find its correct chronological position. The time required depends on the number of existing events.

### 4.3 BinarySearchTree

The BinarySearchTree stores incidents according to their incident IDs.

- Insert: O(log n) average, O(n) worst
- Search: O(log n) average, O(n) worst
- Delete: O(log n) average, O(n) worst
- In-Order Traversal: O(n)
- Space: O(n)

The BST organizes smaller incident IDs on the left and larger incident IDs on the right. Its searching and insertion performance depends on the height of the tree.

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
