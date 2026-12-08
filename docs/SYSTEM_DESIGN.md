# Cybersecurity Incident and Network Investigation Tracker

## System Design Documentation

### 1. System Overview

The Cybersecurity Incident and Network Investigation Tracker is a Java-based application designed to monitor network devices, manage security alerts, prioritize investigation, and track cybersecurity incidents.

The system uses custom and Java data structures to organize information, analyze network connections, prioritize alerts, and support incident investigation.

The application is divided into three main areas:

- **`Network Management`:** Handles network devices and their connections using a graph data structure.
- **`Alert Management`:** Handles incoming security alerts, prioritization, investigation actions, and undo functionality.
- **`Incident Management`:** Handles incident records, timelines, searching, sorting, and benchmarking.

The system integrates these components through a main menu in `Main.java`.

### 2. Network Management Module

The Network Management Module represents network devices, stores their connections, and analyzes how devices are connected during a cybersecurity incident.

The module uses a graph data structure to represent the network. Devices are represented as nodes, while connections between devices are represented as edges.

The module supports the following operations:

- Register network devices.
- Add undirected connections between devices.
- Check whether a device exists.
- Retrieve the devices directly connected to a device.
- Traverse the network using Breadth-First Search (BFS).
- Traverse the network using Depth-First Search (DFS).
- Identify devices that may be affected when a device is compromised.
- Validate device IDs and prevent self-connections.

### 3. Network Management Files

| File | Responsibility |
|---|---|
| `Device.java` | Represents a network device and validates its device ID, device type, and IP address |
| `NetworkGraph.java` | Stores devices and connections using an adjacency list and implements BFS and DFS |
| `NetworkGraphTest.java` | Tests device registration, connections, BFS, DFS, invalid devices, unknown devices, and self-connections |
| `SYSTEM_DESIGN.md` | Documents the network management module, class design, data structures, algorithms, and testing plan |
| `.gitignore` | Prevents compiled files, IDE files, build output, and temporary files from being uploaded |

### 4. Device Class Design

The `Device` class represents a network device such as a workstation, router, server, firewall, or database.

Each device contains the following information:

| Field | Data Type | Description |
|---|---|---|
| `deviceId` | `String` | Unique identifier for the device |
| `deviceType` | `String` | Type of device, such as router, server, or workstation |
| `ipAddress` | `String` | IP address assigned to the device |

The `Device` class uses private fields and public getter and setter methods. This follows the encapsulation principle because device data cannot be accessed or modified directly from outside the class.

The class validates input before storing data:

- Device ID cannot be null or empty.
- Device type cannot be null or empty.
- IP address cannot be null or empty.
- Input values are trimmed to remove unnecessary spaces.
- Invalid input throws an `IllegalArgumentException`.

### 5. NetworkGraph Class Design

The `NetworkGraph` class stores network devices and their connections using an adjacency list.

The graph uses a `HashMap`, where each device ID is a key. Each device ID has an `ArrayList` that stores the IDs of devices directly connected to it.

Connections are undirected. If `Router1` connects to `Server1`, then `Server1` is also connected to `Router1`.

#### Main Methods

| Method | Purpose |
|---|---|
| `addDevice(String deviceId)` | Adds a new device to the graph |
| `addConnection(String device1, String device2)` | Adds an undirected connection between two devices |
| `hasDevice(String deviceId)` | Checks whether a device exists in the graph |
| `getConnections(String deviceId)` | Returns the devices directly connected to a device |
| `breadthFirstSearch(String startDevice)` | Performs BFS starting from a device |
| `depthFirstSearch(String startDevice)` | Performs DFS starting from a device |

### 6. Network Graph Example

The following network shows four connected devices:

```text
Router1 -- Server1
Router1 -- Workstation1
Server1 -- Firewall1
```

The graph can be represented using an adjacency list:

```text
Router1 -> [Server1, Workstation1]
Server1 -> [Router1, Firewall1]
Workstation1 -> [Router1]
Firewall1 -> [Server1]
```

In this example, `Router1` is directly connected to `Server1` and `Workstation1`. `Server1` is directly connected to `Router1` and `Firewall1`.

### 7. Breadth-First Search

Breadth-First Search, or BFS, starts at a source device and visits all directly connected devices before moving to devices farther away.

BFS uses a queue to process devices in the order they were discovered. It also uses a visited map to prevent a device from being visited more than once.

Starting from `Router1`, BFS visits:

```text
Router1 -> Server1 -> Workstation1 -> Firewall1
```

BFS is useful during a cybersecurity incident because it can identify all devices reachable from a compromised device.

For example, if `Router1` is compromised, BFS can identify `Server1`, `Workstation1`, and `Firewall1` as potentially affected devices.

### 8. Depth-First Search

Depth-First Search, or DFS, starts at a source device and follows one path as deeply as possible before returning to explore other paths.

DFS uses recursion and a visited map to prevent revisiting the same device.

Starting from `Router1`, DFS may visit:

```text
Router1 -> Server1 -> Firewall1 -> Workstation1
```

DFS is useful for exploring possible paths through a network. It helps investigators understand how an attacker may have moved from one device to another.

The exact DFS order can change depending on the order in which connections were added, but DFS must still visit every device reachable from the starting device.

### 9. Connected-Device Analysis

The Network Management Module supports connected-device analysis using BFS and DFS.

If a security incident affects one device, BFS can identify all devices reachable from that device. This helps determine the possible scope of the incident.

For example:

```text
Compromised Device: Router1

Affected Devices:
Router1
Server1
Workstation1
Firewall1
```

This information can help investigators determine which devices may need further inspection.

### 10. Class Diagram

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
        +toString()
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

    Device "1" -- "0..*" NetworkGraph : stored in
```

### 11. Data Structures and Algorithms

| Requirement | Data Structure / Algorithm | Reason |
|---|---|---|
| Store network devices and connections | Graph using adjacency list | Efficiently represents device relationships |
| Store device IDs and connection lists | `HashMap` and `ArrayList` | Provides fast device lookup and flexible connection storage |
| Find connected devices | BFS | Visits devices level by level and identifies reachable devices |
| Explore network paths | DFS | Follows one path deeply before exploring other paths |
| Prevent repeated visits | Visited map | Ensures each device is processed only once |
| Process BFS devices | Queue | Maintains the correct breadth-first traversal order |

### 12. Big-O Complexity

Let:

- `V` be the number of devices.
- `E` be the number of network connections.

| Operation | Time Complexity | Auxiliary Space | Explanation |
|---|---:|---:|---|
| Add device | O(1) average case | O(1) | HashMap insertion takes constant time on average |
| Add connection | O(1) average case | O(1) | Adding to the end of an ArrayList takes constant time |
| Check device exists | O(1) average case | O(1) | HashMap lookup takes constant time on average |
| Get connections | O(1) average case | O(1) | HashMap lookup returns the connection list |
| BFS | O(V + E) | O(V) | May visit every device and examine every connection |
| DFS | O(V + E) | O(V) | May visit every device and examine every connection |

BFS and DFS have the same time complexity because both may need to visit every reachable device and examine every connection in the graph.

### 13. Validation and Error Handling

The Network Management Module validates user input and handles boundary cases.

| Case | Handling |
|---|---|
| Null device ID | Reject the input and throw an `IllegalArgumentException` |
| Empty device ID | Reject the input and throw an `IllegalArgumentException` |
| Device ID with extra spaces | Trim the input before storing it |
| Duplicate device ID | Do not create a duplicate device; reuse the existing device |
| Device connecting to itself | Reject the connection and throw an `IllegalArgumentException` |
| Unknown device in BFS or DFS | Return an empty list |
| Null device ID in BFS or DFS | Return an empty list |

### 14. Testing Plan

The `NetworkGraphTest` class tests normal, boundary, and invalid-operation cases.

| Test | Purpose |
|---|---|
| Add devices | Verifies that valid devices can be added and unknown devices do not exist |
| Add connections | Verifies that connections are created correctly between devices |
| Connection lookup | Verifies that a device returns its correct direct connections |
| BFS | Verifies that BFS visits all reachable devices starting from the source device |
| DFS | Verifies that DFS visits all reachable devices starting from the source device |
| Unknown-device search | Verifies that BFS and DFS return empty lists for unknown devices |
| Invalid device | Verifies that an empty device ID is rejected |
| Self-connection | Verifies that a device cannot connect to itself |

### 15. Future Improvements

The Network Management Module can be improved by adding the following features:

- Store complete `Device` objects instead of only device IDs.
- Add device status, such as online, offline, or compromised.
- Add timestamps for device registration and connections.
- Prevent duplicate connections between the same two devices.
- Add methods to remove devices and connections.
- Add a method to find the shortest path between two devices.
- Add a method that returns only affected devices when a device is compromised.

### 16. Conclusion

The Network Management Module provides the foundation for analyzing network connectivity during a cybersecurity incident.

The module uses a graph data structure, adjacency list, BFS, DFS, validation, and testing to represent devices, manage connections, and identify potentially affected devices. This information can support alert management and incident investigation in the complete Cybersecurity Incident and Network Investigation Tracker.
