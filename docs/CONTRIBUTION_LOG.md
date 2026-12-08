# Contribution Log

This document records the responsibilities and contributions of each team member throughout the development of the Cybersecurity Incident Tracker.

## Member 1 – Network Management | Cawaling

* **GitHub Account:** `cawalingjnx`
* **Branch:** `feature/network-graph`

### Modules Completed
* `Device` model
* `NetworkGraph` (adjacency list implementation)
* BFS and DFS traversal algorithms
* Input validation
* `NetworkGraphTest` unit test suite
* `SYSTEM_DESIGN.md` documentation
* `.gitignore` configuration

### Commits
1. Improve `Device` model with input validation
2. Improve `NetworkGraph` validation and traversal methods
3. Add normal, boundary, and invalid `NetworkGraph` tests
4. Document network graph design, traversal, and complexity
5. Add Java, IDE, and build-output files to `.gitignore`

### Pull Request
* Opened pull request from `feature/network-graph` to `main`
* Requested peer review from a team member
* Merged after review approval

### Tests Written
* **Core functionality:** Add devices, add connections, connection lookup
* **Traversals:** BFS traversal, DFS traversal
* **Edge & error cases:** Unknown-device search, invalid device, self-connection

### Bugs Fixed
* Prevented empty and `null` device IDs
* Prevented self-connections between devices
* Fixed missing `NetworkGraph` class during compilation by compiling source and test files together
* Prevented compiled output files from being committed via `.gitignore`

## Member 2 – Alert Management

**Assigned Responsibilities:**

- Develop `Alert.java`.
- Develop `CustomStack.java`.
- Develop `CustomQueue.java`.
- Develop `MinHeap.java`.
- Develop `GreedyAlertSelector.java`.
- Develop `AlertManager.java`.
- Implement alert management operations using stack, queue, and priority-based processing.
- Prepare the necessary test cases for the implemented classes.

**Contributions:**

- **GitHub Account:** espallagarxeanclaud-wq
- **Branch:** `feature/alert-triage`

### Modules Completed

- Alert model for storing and managing alert information.
- Custom stack implementation for managing the latest alerts using LIFO.
- Custom circular queue implementation for handling alerts using FIFO.
- Min-heap implementation for organizing alerts based on severity priority.
- Greedy alert selector for processing the highest-priority alerts.
- Alert manager for integrating the alert management operations through a menu-driven interface.

### Commits

- Add Alert model for managing alert records
- Implement custom stack for alert management
- Implement circular queue for alert handling
- Implement min-heap for severity-based alert prioritization
- Add greedy alert selector for priority-based processing
- Implement AlertManager menu and alert operations

### Pull Request

- Opened pull request from `feature/alert-triage` to `main`
- Requested peer review from a team member
- Merged into `main` after review approval

## Member 3 – Incident Management

**Assigned Responsibilities:**
- Develop `Incident.java`.
- Develop `CustomLinkedList.java`.
- Develop `BinarySearchTree.java`.
- Develop `SortAlgorithms.java`.
- Develop `SearchAlgorithms.java`.
- Prepare the complexity and benchmark report.

**Contributions:**
* **GitHub Account:** `manlubatanjosh-stack`
* **Branch:** `feature/incident-search-sort`

### Modules Completed

### Commits
1. Add Incident model for managing incident records
2. Implement custom linked list for incident timeline events
3. Implement binary search tree for incident ID management
4. Add five sorting algorithms for incident data management
5. Add sequential and binary search algorithms
6. Add unit tests for custom linked-list operations
7. Add unit tests for binary search tree operations
8. Add unit tests for sorting algorithms
9. Add unit tests for searching algorithms

### Pull Request
* Opened pull request from `feature/incident-search-sort` to `main`
* Requested peer review from a team member
* Merged after review approval
