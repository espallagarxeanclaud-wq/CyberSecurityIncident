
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
- Develop `CustomQueue.java`.
- Develop `CustomStack.java`.
- Develop `MinHeap.java`.
- Develop `GreedyAlertSelector.java`.
- Integrate the system components through `Main.java`.

**Contributions:**
- To be updated as development progresses.

## Member 3 – Incident Management

**Assigned Responsibilities:**
- Develop `Incident.java`.
- Develop `CustomLinkedList.java`.
- Develop `BinarySearchTree.java`.
- Develop `SortAlgorithms.java`.
- Develop `SearchAlgorithms.java`.
- Prepare the complexity and benchmark report.

**Contributions:**
- To be updated as development progresses.

## Shared Responsibilities

All team members are expected to:

- Review and test the integrated application.
- Create individual feature branches.
- Make at least five meaningful commits.
- Open at least one Pull Request.
- Review another member's Pull Request.
- Participate in testing and project presentation.
- Update this contribution log as work progresses.
