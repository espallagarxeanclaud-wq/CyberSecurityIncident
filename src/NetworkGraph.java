
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class NetworkGraph {

    private final Map<String, List<String>> adjacencyList = new HashMap<>();

    public void addDevice(String deviceId) {
        if (deviceId == null || deviceId.trim().isEmpty()) {
            throw new IllegalArgumentException("Device ID cannot be empty.");
        }

        String id = deviceId.trim();

        if (!adjacencyList.containsKey(id)) {
            adjacencyList.put(id, new ArrayList<>());
        }
    }

    public void addConnection(String first, String second) {
        if (!hasDevice(first) || !hasDevice(second)) {
            throw new IllegalArgumentException("Both devices must exist.");
        }

        first = first.trim();
        second = second.trim();

        if (first.equals(second)) {
            throw new IllegalArgumentException("A device cannot connect to itself.");
        }

        if (!adjacencyList.get(first).contains(second)) {
            adjacencyList.get(first).add(second);
        }

        if (!adjacencyList.get(second).contains(first)) {
            adjacencyList.get(second).add(first);
        }
    }

    public boolean hasDevice(String deviceId) {
        return deviceId != null
                && adjacencyList.containsKey(deviceId.trim());
    }

    public List<String> getConnections(String deviceId) {
        if (!hasDevice(deviceId)) {
            return new ArrayList<>();
        }

        return new ArrayList<>(adjacencyList.get(deviceId.trim()));
    }

    public List<String> breadthFirstSearch(String startDevice) {
        List<String> visitedOrder = new ArrayList<>();
        Map<String, Boolean> visited = new HashMap<>();
        Queue<String> queue = new LinkedList<>();

        if (!hasDevice(startDevice)) {
            return visitedOrder;
        }

        String start = startDevice.trim();

        visited.put(start, true);
        queue.add(start);

        while (!queue.isEmpty()) {
            String currentDevice = queue.poll();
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

        if (!hasDevice(startDevice)) {
            return visitedOrder;
        }

        depthFirstSearchHelper(
                startDevice.trim(),
                visited,
                visitedOrder
        );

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
            depthFirstSearchHelper(neighbor, visited, visitedOrder);
        }
    }
}
