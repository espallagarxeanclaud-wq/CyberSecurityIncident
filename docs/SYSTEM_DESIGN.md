# Cybersecurity Incident and Network Investigation Tracker

## System Design Documentation

### 1. System Overview

The Cybersecurity Incident and Network Investigation Tracker is a Java-based application designed to monitor network devices, manage security alerts, prioritize investigation, and track cybersecurity incidents.

The system uses custom and Java data structures to organize information, analyze network connections, prioritize alerts, and support incident investigation.

The application is divided into three main areas:

- **Network Management:** Handles network devices and their connections using a graph data structure.
- **Alert Management:** Handles incoming security alerts, prioritization, investigation actions, and undo functionality.
- **Incident Management:** Handles incident records, timelines, searching, sorting, and benchmarking.

The system integrates these components through a main menu in `Main.java`.

### 2. System Components and Responsibilities

The system is divided into three main modules. Each team member is responsible for specific components.

#### Member 1 — Network Management

| File | Responsibility |
|---|---|
| `Device.java` | Represents network devices such as workstations, routers, servers, and databases |
| `NetworkGraph.java` | Stores devices and connections; implements BFS, DFS, and connected-device analysis |
| `NetworkGraphTest.java` | Tests device registration, connections, BFS, DFS, invalid devices, and duplicate devices |
| `SYSTEM_DESIGN.md` | Creates the first system and class diagram; all members review and improve it |
| `.gitignore` | Prevents compiled and unnecessary files from being uploaded |

#### Member 2 — Alert Management

| File | Responsibility |
|---|---|
| `Alert.java` | Represents and validates security alerts |
| `CustomQueue.java` | Stores incoming alerts using the First-In, First-Out principle |
| `CustomStack.java` | Tracks investigation actions and supports undo operations |
| `MinHeap.java` | Prioritizes alerts based on severity or priority |
| `GreedyAlertSelector.java` | Selects the next alert for investigation using a greedy approach |
| `Main.java` | Integrates the system components through the main application menu |

#### Member 3 — Incident Management

| File | Responsibility |
|---|---|
| `Incident.java` | Represents cybersecurity incidents |
| `CustomLinkedList.java` | Stores incident timeline events in chronological order |
| `BinarySearchTree.java` | Stores incidents by incident ID and supports efficient searching |
| `SortAlgorithms.java` | Implements Bubble, Selection, Insertion, Merge, and Quick Sort |
| `SearchAlgorithms.java` | Implements Sequential Search, iterative Binary Search, and recursive Binary Search |
| `COMPLEXITY_AND_BENCHMARK_REPORT.md` | Leads the Big-O report and benchmark testing |
| `README.md` | Creates the first version with compile, run, and test instructions |

### 3. System Workflow

The Cybersecurity Incident Tracker follows this sequence of operations:

1. **Network Setup:** Network devices are registered and their connections are stored in the `NetworkGraph`.
2. **Alert Generation:** Security alerts are received and added to the `CustomQueue`.
3. **Alert Prioritization:** The `MinHeap` and `GreedyAlertSelector` determine which alerts should be investigated first.
4. **Investigation:** Investigation actions are recorded using the `CustomStack`, allowing previous actions to be undone.
5. **Incident Management:** Identified security incidents are recorded and organized using the incident management components.
6. **System Integration:** `Main.java` connects the modules and allows users to interact with the system through a menu.

The `NetworkGraph` supports BFS and DFS traversal to examine connected devices and identify potentially affected parts of the network.

### 4. System Architecture Diagram

```mermaid
flowchart TD
    A[Main.java - Main Menu]

    A --> B[Network Management]
    A --> C[Alert Management]
    A --> D[Incident Management]

    B --> E[Device.java]
    B --> F[NetworkGraph.java]
    F --> G[BFS and DFS]

    C --> H[Alert.java]
    C --> I[CustomQueue.java]
    C --> J[MinHeap.java]
    C --> K[GreedyAlertSelector.java]
    C --> L[CustomStack.java]

    D --> M[Incident.java]
    D --> N[CustomLinkedList.java]
    D --> O[BinarySearchTree.java]
    D --> P[SortAlgorithms.java]
    D --> Q[SearchAlgorithms.java]
```

### 5. Data Structure Choices

| Requirement | Data Structure / Algorithm | Reason |
|---|---|---|
| Store network devices and connections | Graph using adjacency list | Efficiently represents device relationships |
| Find connected devices | BFS | Visits devices level by level and finds the shortest connection path in an unweighted graph |
| Explore possible network paths | DFS | Follows one path deeply before exploring another |
| Store incoming alerts | Custom queue | Preserves First-In, First-Out alert order |
| Prioritize alerts | Custom min-heap and Java PriorityQueue with Comparator | Selects the highest-priority alert efficiently |
| Store investigation actions | Custom stack | Supports Last-In, First-Out undo behavior |
| Store incident timeline events | Custom linked list | Allows chronological event storage and flexible insertion |
| Store and search incidents by ID | Custom binary search tree | Supports organized incident lookup |
| Sort alert records | Bubble, Selection, Insertion, Merge, and Quick Sort | Required comparison of sorting algorithms |
| Search alert records | Sequential Search, iterative Binary Search, recursive Binary Search | Required comparison of search algorithms |

### 6. Class Diagram

```mermaid
classDiagram
    class Device {
        -String deviceId
        -String deviceType
        -String ipAddress
        +getDeviceId()
        +getDeviceType()
        +getIpAddress()
        +setDeviceId()
        +setDeviceType()
        +setIpAddress()
    }

    class NetworkGraph {
        -Map adjacencyList
        +addDevice()
        +addConnection()
        +hasDevice()
        +getConnections()
        +breadthFirstSearch()
        +depthFirstSearch()
    }

    class Alert {
        -String alertId
        -String deviceId
        -int severity
        -String category
        -String timestamp
    }

    class Incident {
        -String incidentId
        -String status
        -int severity
        -String analyst
        -CustomLinkedList timeline
    }

    Device "1" -- "0..*" NetworkGraph : stored in
    Alert "0..*" -- "1" Device : associated with
    Incident "0..*" -- "1" Device : linked to
```

### 7. Network Graph Design

The `NetworkGraph` class uses an adjacency list to represent devices and connections.

Each device is stored as a key in a `HashMap`. Each device has a list of directly connected devices.

Connections are undirected. If `Router1` connects to `Server1`, then `Server1` also connects to `Router1`.

#### Example Network

```text
Router1 -- Server1
Router1 -- Workstation1
Server1 -- Firewall1
```

#### Adjacency List

```text
Router1 -> [Server1, Workstation1]
Server1 -> [Router1, Firewall1]
Workstation1 -> [Router1]
Firewall1 -> [Server1]
```

#### Breadth-First Search

BFS starts at a source device and visits all directly connected devices before moving to devices farther away.

Starting from `Router1`:

```text
Router1 -> Server1 -> Workstation1 -> Firewall1
```

BFS is useful for identifying all devices reachable from an affected device and finding the shortest number of connections in an unweighted network.

#### Depth-First Search

DFS starts at a source device and follows one path as deeply as possible before returning to explore other paths.

Starting from `Router1`:

```text
Router1 -> Server1 -> Firewall1 -> Workstation1
```

DFS is useful for exploring possible paths through the network.

#### Affected-Device Analysis

If an incident affects `Router1`, BFS identifies all devices reachable from `Router1`:

```text
Router1
Server1
Workstation1
Firewall1
```

This helps investigators determine which devices may be affected by a security incident.

### 8. Big-O Complexity

Let:

- `V` be the number of devices.
- `E` be the number of network connections.
- `n` be the number of alert or incident records.
- `h` be the height of the binary search tree.

#### Network Graph Operations

| Operation | Time Complexity | Auxiliary Space | Explanation |
|---|---:|---:|---|
| Add device | O(1) average case | O(1) | HashMap insertion takes constant time on average |
| Add connection | O(1) average case | O(1) | Adding to the end of an ArrayList takes constant time |
| Check device exists | O(1) average case | O(1) | HashMap lookup takes constant time on average |
| Get connections | O(1) average case | O(1) | HashMap lookup returns the connection list |
| BFS | O(V + E) | O(V) | May visit every device and examine every connection |
| DFS | O(V + E) | O(V) | May visit every device and examine every connection |

#### Alert Operations

| Operation | Time Complexity | Auxiliary Space | Explanation |
|---|---:|---:|---|
| Enqueue alert | O(1) | O(1) | Adds an alert to the rear of the queue |
| Dequeue alert | O(1) | O(1) | Removes an alert from the front of the queue |
| Insert alert into min-heap | O(log n) | O(1) | Heap insertion may move the element up the tree |
| Extract highest-priority alert | O(log n) | O(1) | Heap extraction may move the last element down the tree |
| Greedy alert selection | O(n log n) | O(n) | Depends on heap construction and selection process |

#### Incident Operations

| Operation | Time Complexity | Auxiliary Space | Explanation |
|---|---:|---:|---|
| Add timeline event | O(1) | O(1) | Adds an event to the linked list |
| Search incident by ID in BST | O(h) | O(h) | Search follows a path from root to leaf |
| Sequential search | O(n) | O(1) | Checks each record one at a time |
| Iterative binary search | O(log n) | O(1) | Repeatedly divides the sorted search range |
| Recursive binary search | O(log n) | O(log n) | Uses recursion stack space |
| Bubble sort | O(n^2) | O(1) | Repeatedly compares adjacent elements |
| Selection sort | O(n^2) | O(1) | Repeatedly selects the minimum element |
| Insertion sort | O(n^2) | O(1) | Shifts elements to insert each record |
| Merge sort | O(n log n) | O(n) | Divides the list and merges sorted halves |
| Quick sort | O(n log n) average case | O(log n) average case | Partitions data recursively |

### 9. Validation and Error Handling

The system validates user input and handles boundary cases.

| Case | Handling |
|---|---|
| Empty device ID | Reject the input and display an error message |
| Null device ID | Reject the input and display an error message |
| Duplicate device ID | Do not create a duplicate device; reuse the existing device |
| Device connecting to itself | Reject the connection and display an error message |
| Empty alert queue | Display a message that no alerts are available |
| Empty investigation stack | Display a message that there is no action to undo |
| Empty incident list | Display a message that no incidents exist |
| Missing incident ID | Display a message that the incident was not found |
| Duplicate incident ID | Reject the duplicate and display an error message |
| Invalid severity value | Reject the input and ask for a valid severity |
| Invalid menu choice | Display an error message and show the menu again |
| Binary search on unsorted data | Prevent binary search; binary search must only run on sorted data |

### 10. Testing Plan

Each custom data structure and algorithm will be tested using normal, boundary, and invalid-operation cases.

| Component | Normal Test | Boundary Test | Invalid Test |
|---|---|---|---|
| Device | Create a valid device | Create a device with minimum valid input | Null, empty, or duplicate device ID |
| NetworkGraph | Add devices and connections | Search an unknown device | Self-connection or empty device ID |
| CustomQueue | Enqueue and dequeue alerts | Peek or dequeue an empty queue | Invalid alert input |
| CustomStack | Push and pop actions | Peek or pop an empty stack | Invalid action input |
| MinHeap | Insert and extract alerts | Insert duplicate priorities | Extract from an empty heap |
| GreedyAlertSelector | Select the highest-priority alert | Select from one alert | Select from an empty alert list |
| CustomLinkedList | Add and remove events | Access first and last events | Invalid index or empty-list removal |
| BinarySearchTree | Insert and search incidents | Search minimum and maximum IDs | Duplicate IDs or missing IDs |
| Sorting algorithms | Sort normal data | Sort empty, one-item, and duplicate data | Sort null or invalid records |
| Searching algorithms | Search existing records | Search first and last records | Search missing records; prevent binary search on unsorted data |

### 11. Benchmark Plan

The team will benchmark sorting and searching algorithms using identical copies of the same input data.

The benchmark will use at least three input sizes:

| Input Size | Number of Records | Purpose |
|---|---:|---|
| Small | 100 | Tests basic performance |
| Medium | 1,000 | Tests performance with moderate data |
| Large | 10,000 | Tests performance with larger data |

Each algorithm will receive the same unsorted input data. The team will measure execution time in milliseconds and record the results in `COMPLEXITY_AND_BENCHMARK_REPORT.md`.

The benchmark will compare:

- Bubble Sort
- Selection Sort
- Insertion Sort
- Merge Sort
- Quick Sort
- Sequential Search
- Iterative Binary Search
- Recursive Binary Search

Binary search will only be used after the data has been sorted.

### 12. Design Considerations

The system is designed around the following principles:

- **Modularity:** The application is divided into three modules to make development and maintenance easier.
- **Data Structure Application:** Each module uses appropriate data structures to organize and process information.
- **Algorithm Efficiency:** Searching, sorting, traversal, and alert prioritization algorithms improve system operations.
- **Data Validation:** Input data is checked to prevent invalid or duplicate records.
- **Integration:** All modules work together through the main application menu.
- **Testability:** Each component has tests for normal, boundary, and invalid cases.
- **Documentation:** Big-O analysis, benchmark results, and contribution logs are maintained in the repository.

### 13. Conclusion

The Cybersecurity Incident Tracker combines custom data structures, graph traversal, sorting, searching, and greedy decision-making to support network monitoring, security alert management, and incident tracking.

Member 1 implements the network graph, Device model, BFS, DFS, connected-device analysis, tests, and system design documentation. Member 2 implements alert management, queue, stack, heap, greedy selection, and integration. Member 3 implements incident management, linked list, BST, sorting, searching, and benchmarking.

The team will integrate all modules through `Main.java`, test the complete application, document complexity and benchmark results, and demonstrate the system using a complete cybersecurity incident scenario.
