import java.util.*;

public class NetworkGraph {
    private Map<String, List<String>> adjacencyList;

    public NetworkGraph() {
        adjacencyList = new HashMap<>();
    }

    public void addDevice(String deviceId) {
        if (deviceId == null || deviceId.trim().isEmpty()) {
            throw new IllegalArgumentException("Device ID cannot be null or empty");
        }

        String cleanDeviceId = deviceId.trim();
        adjacencyList.putIfAbsent(cleanDeviceId, new ArrayList<>());
    }

    public void addConnection(String device1, String device2) {
        if (device1 == null || device2 == null) {
            throw new IllegalArgumentException("Device IDs cannot be null");
        }

        String firstDevice = device1.trim();
        String secondDevice = device2.trim();

        if (firstDevice.isEmpty() || secondDevice.isEmpty()) {
            throw new IllegalArgumentException("Device IDs cannot be empty");
        }

        if (firstDevice.equals(secondDevice)) {
            throw new IllegalArgumentException("A device cannot connect to itself.");
        }
        
        addDevice(firstDevice);
        addDevice(secondDevice);

        adjacencyList.get(firstDevice).add(secondDevice);
        adjacencyList.get(secondDevice).add(firstDevice);
    }

    public boolean hasDevice(String deviceId) {
        if (deviceId == null) {
            return false;
        }

        return adjacencyList.containsKey(deviceId.trim());
    }

    public List<String> getConnections(String deviceId) {
        if (deviceId == null || !adjacencyList.containsKey(deviceId.trim())) {
            return new ArrayList<>();
        }
        
        return new ArrayList<>(adjacencyList.get(deviceId.trim()));
    }

    public List<String> breadthFirstSearch(String startDevice) {
        List<String> visitedOrder = new ArrayList<>();
        Queue<String> queue = new LinkedList<>();
        Map<String, Boolean> visited = new HashMap<>();

        if (startDevice == null || !adjacencyList.containsKey(startDevice.trim())) {
            return visitedOrder;
        }

        String start = startDevice.trim();
        queue.add(start);
        visited.put(start, true);

        while (!queue.isEmpty()) {
            String currentDevice = queue.remove();
            visitedOrder.add(currentDevice);

            for (String neighbor : adjacencyList.get(currentDevice)) {
                if (!visited.containsKey(neighbor)) {
                    visited.put(neighbor, true);
                    queue.add(neighbor);
                }
            }
        }

        return visitedOrder;
    }

    public List<String> depthFirstSearch(String startDevice) {
        List<String> visitedOrder = new ArrayList<>();
        Map<String, Boolean> visited = new HashMap<>();
        
        if (startDevice == null || !adjacencyList.containsKey(startDevice.trim())) {
            return visitedOrder;
        }
        
        depthFirstSearchHelper(startDevice.trim(), visited, visitedOrder);

        return visitedOrder;
    }

    private void depthFirstSearchHelper(
            String currentDevice,
            Map<String, Boolean> visited,
            List<String> visitedOrder
    ) {
        if (visited.containsKey(currentDevice)) {
            return;
        }

        visited.put(currentDevice, true);
        visitedOrder.add(currentDevice);

        for (String neighbor : adjacencyList.get(currentDevice)) {
            dFSHelper(neighbor, visited, visitedOrder);
        }
    }
}

