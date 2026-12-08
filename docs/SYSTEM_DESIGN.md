# Cybersecurity Incident Tracker
## System Design Documentation

### 1. System Overview

The Cybersecurity Incident Tracker is a Java-based application designed to monitor network devices, manage security alerts, and track cybersecurity incidents.

The system uses different data structures and algorithms to organize information, prioritize alerts, analyze network connections, and support incident investigation.

The application is divided into three main areas:

- **Network Management:** Handles network devices and their connections using graph data structures.
- **Alert Management:** Handles incoming security alerts, prioritization, and investigation actions.
- **Incident Management:** Handles incident records, searching, sorting, and tracking.

The system integrates these components through a main menu in `Main.java`.

### 2. System Components and Responsibilities

The system is divided into three main modules, with each team member responsible for specific components.

#### Member 1 – Network Management

- `Device.java` – Represents network devices such as workstations, routers, servers, and databases.
- `NetworkGraph.java` – Manages network devices and their connections using a graph data structure.
- `NetworkGraphTest.java` – Tests device registration, network connections, BFS, DFS, and invalid or duplicate devices.

#### Member 2 – Alert Management

- `Alert.java` – Represents and validates security alerts.
- `CustomQueue.java` – Stores incoming alerts using the First-In, First-Out (FIFO) principle.
- `CustomStack.java` – Tracks investigation actions and supports undo operations.
- `MinHeap.java` – Prioritizes alerts based on their severity or priority.
- `GreedyAlertSelector.java` – Selects the next alert for investigation using a greedy approach.
- `Main.java` – Integrates the system components through the main application menu.

#### Member 3 – Incident Management

- `Incident.java` – Represents cybersecurity incidents.
- `CustomLinkedList.java` – Stores incident records.
- `BinarySearchTree.java` – Organizes incidents for efficient searching.
- `SortAlgorithms.java` – Provides sorting operations.
- `SearchAlgorithms.java` – Provides searching operations.

### 3. System Workflow

The Cybersecurity Incident Tracker follows a sequence of operations to manage network devices, security alerts, and cybersecurity incidents.

1. **Network Setup:** Network devices are registered and their connections are stored in the NetworkGraph.
2. **Alert Generation:** Security alerts are received and added to the CustomQueue.
3. **Alert Prioritization:** The MinHeap and GreedyAlertSelector help determine which alerts should be investigated first.
4. **Investigation:** Investigation actions are recorded using the CustomStack, allowing previous actions to be undone.
5. **Incident Management:** Identified security incidents are recorded and organized using the incident management components.
6. **System Integration:** Main.java connects the different modules and allows users to interact with the system through a menu.

The NetworkGraph also supports BFS and DFS traversal to examine connected devices and help identify potentially affected parts of the network.


### 4. System Architecture Diagram

The following diagram illustrates how the three main modules interact within the Cybersecurity Incident Tracker.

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

### 5. Design Considerations

The system is designed around the following principles:

- **Modularity:** The application is divided into three modules to make development and maintenance easier.
- **Data Structure Application:** Each module uses appropriate data structures to organize and process information.
- **Algorithm Efficiency:** Searching, sorting, traversal, and alert prioritization algorithms are used to improve system operations.
- **Data Validation:** Input data should be checked to prevent invalid or duplicate records.
- **Integration:** All modules must work together through the main application menu.

The team will finalize the exact methods, data fields, and connections between classes before implementation.


### 6. Conclusion

The Cybersecurity Incident Tracker combines different data structures and algorithms to support network monitoring, security alert management, and incident tracking.

By dividing the application into three modules, each team member can develop and test their assigned components independently. These components will eventually be integrated into one Java application.

The final system aims to demonstrate how data structures and algorithms can be applied to a practical cybersecurity-related problem.
