
import java.util.List;

public class NetworkGraphTest {
    public static void main(String[] args) {
        testAddDevices();
        testAddConnections();
        testConnectionLookup();
        testBFS();
        testDFS();
        testUnknownDeviceSearch();
        testInvalidDevice();
        testSelfConnection();

        System.out.println("All NetworkGraph tests passed.");
    }

    private static void testAddDevices() {
        NetworkGraph graph = new NetworkGraph();
        
        graph.addDevice("Router1");
        graph.addDevice("Server1");

        if (!graph.hasDevice("Router1")) {
            throw new AssertionError("Router1 should exist.");
        }

        if (!graph.hasDevice("Server1")) {
            throw new AssertionError("Server1 should exist.");
        }

        if (graph.hasDevice("Laptop1")) {
            throw new AssertionError("Laptop1 should not exist.");
        }

        System.out.println("PASS: Add devices test.");
    }

    private static void testAddConnections() {
        NetworkGraph graph = new NetworkGraph();

        graph.addDevice("Router1");
        graph.addDevice("Server1");
        graph.addDevice("Workstation1");
        
        graph.addConnection("Router1", "Server1");
        graph.addConnection("Router1", "Workstation1");

        List<String> routerConnections = graph.getConnections("Router1");

        if (!routerConnections.contains("Server1")) {
            throw new AssertionError("Router1 should connect to Server1.");
        }

        if (!routerConnections.contains("Workstation1")) {
            throw new AssertionError("Router1 should connect to Workstation1.");
        }

        List<String> serverConnections = graph.getConnections("Server1");
        
        if (!serverConnections.contains("Router1")) {
            throw new AssertionError("Server1 should connect to Router1.");
        }

        System.out.println("PASS: Add connections test.");
    }

    private static void testConnectionLookup() {
        NetworkGraph graph = new NetworkGraph();

        graph.addDevice("Firewall1");
        graph.addDevice("Server1");
        
        graph.addConnection("Firewall1", "Server1");
            
        List<String> connections = graph.getConnections("Firewall1");
            
        if (connections.size() != 1) {
            throw new AssertionError("Firewall1 should have one connection.");
        }

        if (!connections.contains("Server1")) {
            throw new AssertionError("Firewall1 should have connect to Server1.");
        }

        System.out.println("PASS: Connection lookup test.");
    }

    private static void testBFS() {
        NetworkGraph graph = new NetworkGraph();

        graph.addDevice("Router1");
        graph.addDevice("Server1");
        graph.addDevice("Workstation1");
        graph.addDevice("Firewall1");
        
        graph.addConnection("Router1", "Server1");
        graph.addConnection("Router1", "Workstation1");
        graph.addConnection("Server1", "Firewall1");

        List<String> result = graph.breadthFirstSearch("Router1");

        if (result.size() != 4) {
            throw new AssertionError("BFS should visit four devices.");
        }

        if (!result.get(0).equals("Router1")) {
            throw new AssertionError("BFS should start with Router1.");
        }
        
        if (!result.contains("Server1") 
                || !result.contains("Workstation1") 
                || !result.contains("Firewall1")) {
            throw new AssertionError("BFS should visit all connected devices.");
        }

        System.out.println("PASS: BFS test.");
    }

    private static void testDFS() {
        NetworkGraph graph = new NetworkGraph();

        graph.addDevice("Router1");
        graph.addDevice("Server1");
        graph.addDevice("Workstation1");
        graph.addDevice("Firewall1");
        
        graph.addConnection("Router1", "Server1");
        graph.addConnection("Router1", "Workstation1");
        graph.addConnection("Server1", "Firewall1");

        List<String> result = graph.depthFirstSearch("Router1");

        if (result.size() != 4) {
            throw new AssertionError("DFS should visit four devices.");
        }

        if (!result.get(0).equals("Router1")) {
            throw new AssertionError("DFS should start with Router1.");
        }
        
        if (!result.contains("Server1") 
                || !result.contains("Workstation1") 
                || !result.contains("Firewall1")) {
            throw new AssertionError("DFS should visit all connected devices.");
        }

        System.out.println("PASS: DFS test.");
    }

    private static void testUnknownDeviceSearch() {
        NetworkGraph graph = new NetworkGraph();

        graph.addDevice("Router1");
        graph.addDevice("Server1");
        
        graph.addConnection("Router1", "Server1");

        List<String> bFSResult = graph.breadthFirstSearch("UnknownDevice");
        List<String> dFSResult = graph.depthFirstSearch("UnknownDevice");

        if (!bFSResult.isEmpty()) {
                throw new AssertionError("BFS should return an empty list for an unknown device.");
        }

        if (!dFSResult.isEmpty()) {
            throw new AssertionError("DFS should return an empty list for an unknown device.");
        }

        System.out.println("PASS: Unknown-device search test.");
    }

    private static void testInvalidDevice() {
        NetworkGraph graph = new NetworkGraph();
        boolean errorCaught = false;

        try {
            graph.addDevice("");
        } catch (IllegalArgumentException e) {
            errorCaught = true;
        }

        if (!errorCaught) {
                throw new AssertionError("Adding an empty device ID should fail.");
        }

        System.out.println("PASS: Invalid-device test.");
    }

    private static void testSelfConnection() {
        NetworkGraph graph = new NetworkGraph();

        graph.addDevice("Router1");
        boolean errorCaught = false;
        
        try {
            graph.addConnection("Router1", "Router1");
        } catch (IllegalArgumentException e) {
            errorCaught = true;
        }

        if (!errorCaught) {
                throw new AssertionError("A device should not connect to itself.");
        }

        System.out.println("PASS: Self-connection test.");
    }
}
