# SYSTEM DESIGN
## CyberSecurity Incident Management System

### 1. System Overview

The CyberSecurity Incident Management System is a Java-based application designed to organize and manage cybersecurity-related information through three major modules:

1. **Network Management** – Handles network devices and their connections using graph-based operations.
2. **Alert Management** – Handles cybersecurity alerts, including organizing, serving, and prioritizing alerts.
3. **Incident Management** – Handles incident records, searching, sorting, and incident-related information.

The system uses different data structures and algorithms to support the operations of each module.

### 2. System Architecture

The application follows a modular structure in which each major feature is handled by a separate Manager class.

The central `Main.java` serves as the application's entry point and connects the three modules.

**Proposed architecture:**

```text
CyberSecurityIncident
│
├── Main.java
│
├── Network Management
│   ├── NetworkManager.java
│   ├── NetworkGraph.java
│   └── Device.java
│
├── Alert Management
│   ├── AlertManager.java
│   ├── Alert.java
│   ├── CustomStack.java
│   ├── CustomQueue.java
│   ├── MinHeap.java
│   └── GreedyAlertSelector.java
│
└── Incident Management
    ├── IncidentManager.java
    ├── Incident.java
    ├── CustomLinkedList.java
    ├── BinarySearchTree.java
    ├── SearchAlgorithms.java
    └── SortAlgorithms.java
```

Each Manager class is responsible for presenting its module's menu and connecting user selections to the appropriate classes and operations.

### 3. Main Application

**Main.java**

The main application acts as the central controller of the system.

Its responsibilities include:

- Displaying the main application menu.
- Allowing users to select a management module.
- Calling the appropriate Manager class.
- Returning users to the main menu after completing module operations.
- Providing an exit option.

The main menu is expected to contain:

```text
================================
 CYBERSECURITY INCIDENT SYSTEM
================================

1. Network Management
2. Alert Management
3. Incident Management
4. Exit

Enter choice:
```

### 4. System Modules

#### 4.1 Network Management Module

**Purpose:**

Manages network devices and their connections using graph-based data structures.

**Main Classes:**

- `NetworkManager.java` – Handles the Network Management menu.
- `NetworkGraph.java` – Stores and manages connections between devices.
- `Device.java` – Represents individual network devices.

**Expected Operations:**

- Add network devices.
- Establish connections between devices.
- Check whether a device exists.
- Retrieve connected devices.
- Perform Breadth-First Search (BFS).
- Perform Depth-First Search (DFS).

**Data Structure:**

Graph using an adjacency list.

#### 4.2 Alert Management Module

**Purpose:**

Manages cybersecurity alerts and organizes them according to different processing requirements.

**Main Classes:**

- `AlertManager.java` – Handles the Alert Management menu.
- `Alert.java` – Stores alert information.
- `CustomStack.java` – Manages alerts using Last In, First Out (LIFO).
- `CustomQueue.java` – Manages alerts using First In, First Out (FIFO).
- `MinHeap.java` – Organizes alerts according to severity.
- `GreedyAlertSelector.java` – Selects the highest-priority available alert.

**Expected Operations:**

- Add new alerts.
- View stored alerts.
- Remove the latest alert using the stack.
- Serve the next alert using the queue.
- Select the highest-priority alert.
- View the next alert scheduled for priority processing.

**Priority Levels:**

| Severity | Priority |
|---|---:|
| Critical | 1 |
| High | 2 |
| Medium | 3 |
| Low | 4 |

A lower priority number represents a higher processing priority.

**Data Structures and Algorithms:**

- Stack
- Circular Queue
- Min Heap
- Greedy Alert Selection

#### 4.3 Incident Management Module

**Purpose:**

Manages incident records and provides searching, sorting, and timeline-related operations.

**Main Classes:**

- `IncidentManager.java` – Handles the Incident Management menu.
- `Incident.java` – Stores incident information.
- `CustomLinkedList.java` – Stores incident timeline events.
- `BinarySearchTree.java` – Organizes incident records using incident IDs.
- `SearchAlgorithms.java` – Provides sequential and binary searching.
- `SortAlgorithms.java` – Provides different sorting algorithms.

**Expected Operations:**

- Add incident records.
- Search for incidents.
- Sort incident records.
- Manage incident timeline events.
- Retrieve incident information.

**Data Structures and Algorithms:**

- Singly Linked List
- Binary Search Tree
- Sequential Search
- Binary Search
- Bubble Sort
- Selection Sort
- Insertion Sort
- Merge Sort
- Quick Sort

### 5. System Integration

The three modules are developed separately through individual feature branches.

Each module uses its own Manager class to provide a common connection point for the central application.

The integration process follows these steps:

1. Each member develops their assigned module.
2. Each member creates and tests their Manager class.
3. Source files and test files are committed and pushed to their respective feature branches.
4. Each member submits a Pull Request targeting the `main` branch.
5. The team reviews and merges the Pull Requests.
6. The existing `Main.java` is updated to connect all three Manager classes.
7. The complete application is compiled and tested.

### 6. Testing Strategy

The project uses separate test classes to verify the functionality of individual components.

Testing is performed independently from the main application.

**Testing objectives:**

- Verify that data structures perform their expected operations.
- Check correct algorithm behavior.
- Test normal, empty, and full conditions where applicable.
- Identify errors before integrating the modules.
- Verify that existing functionality remains correct after code changes.

Test files are maintained separately from the application's source files.

### 7. Development Tools and Technologies

| Tool / Technology | Purpose |
|---|---|
| Java | Main programming language |
| jGRASP | Java development, compilation, and execution |
| Git | Version control |
| GitHub | Repository hosting and collaboration |
| GitHub Branches | Separate development of assigned features |
| Pull Requests | Code review and integration |
| Java Data Structures | Managing application information |

### 8. Repository Organization

The project follows a structure that separates application source files from test files.

```text
CyberSecurityIncident/
│
├── src/
│   ├── Main.java
│   ├── NetworkManager.java
│   ├── AlertManager.java
│   ├── IncidentManager.java
│   └── Other Java source files
│
├── test/
│   └── Java test files
│
├── README.md
├── SYSTEM_DESIGN.md
└── .gitignore
```

### 9. Conclusion

The CyberSecurity Incident Management System uses a modular design to organize its three major functionalities: Network Management, Alert Management, and Incident Management.

By separating the modules into individual Manager classes, the project allows members to develop their assigned features independently while maintaining a common structure for integration.

The central `Main.java` connects these modules into one application, while separate test classes help verify the correctness and reliability of the implemented components.
