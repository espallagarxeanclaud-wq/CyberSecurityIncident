# System Design – Alert Management

## 1. Project Overview

The Alert Management module is responsible for organizing, storing, and prioritizing cybersecurity alerts within the CyberSecurityIncident system.

It uses different data structures and algorithms to manage alert records and support priority-based alert processing.

## 2. System Components and Responsibilities

The Alert Management module consists of the following components:

| File | Responsibility |
|---|---|
| Alert.java | Represents and validates security alerts. |
| CustomStack.java | Tracks investigation actions and supports stack operations. |
| CustomQueue.java | Stores incoming alerts using the First-In, First-Out principle. |
| MinHeap.java | Prioritizes alerts based on severity or priority. |
| GreedyAlertSelector.java | Selects the next alert for investigation using a greedy approach. |
| CustomStackTest.java | Tests stack operations and behavior. |
| CustomQueueTest.java | Tests queue operations and behavior. |
| MinHeapTest.java | Tests heap operations and priority ordering. |

## 3. Data Structures and Algorithms

### 3.1 Alert Model

The Alert class represents individual cybersecurity alerts. It stores the information associated with an alert and provides methods for accessing and updating its details.

### 3.2 Stack

The CustomStack uses an array-based implementation and follows the Last-In, First-Out (LIFO) principle.

Main operations:
- Push – Adds an alert to the stack.
- Pop – Removes the most recently added alert.
- Peek – Views the top alert.
- IsEmpty – Checks whether the stack contains elements.
- IsFull – Checks whether the stack has reached its capacity.

### 3.3 Circular Queue

The CustomQueue uses a circular array and follows the First-In, First-Out (FIFO) principle.

Main operations:
- Enqueue – Adds an alert to the rear.
- Dequeue – Removes the alert at the front.
- Peek – Views the front alert.
- IsEmpty – Checks whether the queue is empty.
- IsFull – Checks whether the queue is full.

The circular array allows previously occupied positions to be reused.

### 3.4 Min Heap

The MinHeap organizes alerts according to their severity priority.

The implementation assigns numerical priority values to alert severity levels:

| Severity | Priority |
|---|---:|
| Critical | 1 |
| High | 2 |
| Medium | 3 |
| Low | 4 |

Main operations:
- Insert – Adds an alert while maintaining heap order.
- ExtractMin – Removes the highest-priority alert.
- Peek – Views the highest-priority alert.

### 3.5 Greedy Alert Selection

The GreedyAlertSelector uses the MinHeap to select the currently highest-priority alert available.

It follows a greedy approach by selecting the most urgent available alert at each step.

## 4. Module Workflow

1. Alert information is created and stored using the Alert class.
2. Incoming alerts can be organized using the CustomQueue.
3. Investigation actions can be managed using the CustomStack.
4. Alerts are inserted into the MinHeap for priority management.
5. The MinHeap organizes alerts according to their severity.
6. The GreedyAlertSelector retrieves the highest-priority alert.
7. The selected alert can then proceed to the appropriate investigation process.

## 5. Testing

The module includes three dedicated test classes:

- CustomStackTest.java
- CustomQueueTest.java
- MinHeapTest.java

These classes are intended to verify normal operations, empty and full conditions, and priority behavior.

## 6. Implementation Considerations

The Alert Management module follows these design considerations:

- Separate implementation and testing files.
- Array-based data structure implementations.
- Proper handling of empty and full conditions.
- Priority-based alert processing.
- Modular Java class organization.
- Compatibility with the overall CyberSecurityIncident application.

## 7. Conclusion

The Alert Management module provides the data structures and algorithms needed to organize and prioritize cybersecurity alerts.

Through the use of stacks, circular queues, MinHeaps, and greedy selection, the module supports structured alert handling and priority-based processing.

**Project:** CyberSecurityIncident  
**Assigned Member:** Member 2  
**Branch:** feature/alert-triage
