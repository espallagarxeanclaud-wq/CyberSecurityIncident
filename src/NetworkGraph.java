import java.util.*;

public class NetworkGraph {
    private Map<String, List<String>> adjacencyList;

    public NetworkGraph() {
        adjacencyList = new HashMap<>();
    }

    public void addDevice(String deviceId) {
        adjacencyList.putIfAbsent(deviceId, new ArrayList<>());
    }

    public void addConnection(String device1, String device2) {
        addDevice(device1);
        addDevice(device2);

        adjacencyList.get(device1).add(device2);
        adjacencyList.get(device2).add(device1);
    }

    public List<String> getConnections(String deviceId) {
        return adjacencyList.getOrDefault(deviceId, new ArrayList<>());
    }

    public List<String> bFS(String startDevice) {
        List<String> visitedOrder = new ArrayList<>();
        Queue<String> queue = new LinkedList<>();
        Map<String, Boolean> visited = new HashMap<>();

        if (!adjacencyList.containsKey(startDevice)) {
            return visitedOrder;
        }

        queue.add(startDevice);
        visited.put(startDevice, true);

        while (!queue.isEmpty()) {
            String current = queue.remove();
            visitedOrder.add(current);

            for (String neighbor : adjacencyList.get(current)) {
                if (!visited.containsKey(neighbor)) {
                    visited.put(neighbor, true);
                    queue.add(neighbor);
                }
            }
        }

        return visitedOrder;
    }

    public List<String> dFS(String startDevice) {
        List<String> visitedOrder = new ArrayList<>();
        Map<String, Boolean> visited = new HashMap<>();

        dFSHelper(startDevice, visited, visitedOrder);

        return visitedOrder;
    }

    public void dFSHelper(
            String currentDevice,
            Map<String, Boolean> visited,
            List<String> visitedOrder
    ) {
        if (!adjacencyList.containsKey(currentDevice) || visited.containsKey(currentDevice)) {
            return;
        }

        visited.put(currentDevice, true);
        visitedOrder.add(currentDevice);

        for (String neighbor : adjacencyList.get(currentDevice)) {
            dFSHelper(neighbor, visited, visitedOrder);
        }
    }
}

