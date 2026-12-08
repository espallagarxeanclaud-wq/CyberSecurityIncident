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

### 4.4 SortAlgorithms

The SortAlgorithms class implements five sorting algorithms for organizing incident records.

- Bubble Sort: O(n²)
- Selection Sort: O(n²)
- Insertion Sort: O(n²) average and worst
- Merge Sort: O(n log n)
- Quick Sort: O(n log n) average, O(n²) worst

The sorting algorithms arrange incident data into the required order. Their execution time depends on the number of records and the algorithm being used.

### 4.5 SearchAlgorithms

The SearchAlgorithms class implements sequential search and two binary search methods.

- Sequential Search: O(n)
- Iterative Binary Search: O(log n)
- Recursive Binary Search: O(log n)

Sequential search checks elements one at a time, while binary search repeatedly divides the search range in half. Binary search requires sorted data before execution.

## 5. Benchmark Testing Plan

Benchmark testing will evaluate the actual execution performance of the implemented data structures and algorithms.

The following operations will be measured:

| Test | Operation |
|---|---|
| Test 1 | 	Linked List Insertion and Removal |
| Test 2 | 	BST Insertion and Searching |
| Test 3 | 	Sorting Algorithms |
| Test 4 | 	Searching Algorithms |
| Test 5 | BST Deletion |

### Proposed Input Sizes

- 100 alerts
- 500 alerts
- 1,000 alerts

## 6. Benchmark Measurement Method

Java's System.nanoTime() can be used to measure the execution time of each operation.

The measurement process consists of:

1. Prepare the required incident records.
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
| Linked List Insertion | 100 | Pending |
| Linked List Insertion | 1,000 | Pending |
| BST Insertion | 100 | Pending |
| BST Insertion | 1,000 | Pending |
| Bubble Sort | 100 | Pending |
| Bubble Sort | 1,000 | Pending |
| Merge Sort | 100 | Pending |
| Merge Sort | 1,000 | Pending |
| Sequential Search | 100 | Pending |
| Sequential Search | 1,000 | Pending |
| Binary Search | 100 | Pending |
| Binary Search | 1,000 | Pending |


## 8. Performance Discussion

Based on theoretical complexity:

- The Incident class provides constant-time field access and updates.
- The CustomLinkedList requires linear time to insert events in chronological order.
- The BinarySearchTree provides efficient searching and insertion when the tree is reasonably balanced.
- Sorting algorithms have different execution times depending on their implementation.
- Binary search is more efficient than sequential search when working with sorted data.
- The performance of the BST can decrease when its structure becomes unbalanced.

Actual benchmark measurements are required before making conclusions about observed execution performance..

## 9. Conclusion

The Incident Management module uses different data structures and algorithms to organize, manage, sort, and search incident records.

The CustomLinkedList manages chronological timeline events, while the BinarySearchTree supports incident ID management. The sorting and searching algorithms provide different approaches to organizing and retrieving incident information.

The theoretical complexity analysis provides an initial understanding of the module's efficiency. Actual benchmark measurements will be added after the implementations have been tested.

**Project:** CyberSecurityIncident  
**Assigned Member:** Member 3 
**Branch:** feature/incident-search-sort
