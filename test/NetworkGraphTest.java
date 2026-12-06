public class NetworkGraphTest {
    public static void main(String[] args) {
        NetworkGraph graph = new NetworkGraph();

        graph.addDevice("Router1");
        graph.addDevice("Server1");
        graph.addDevice("Workstation1");

        graph.addConnection("Router1", "Server1");
        graph.addConnection("Router1", "Workstation1");

        System.out.println("BFS from Router1: " + graph.bFS("Router1"));
        System.out.println("DFS from Router1: " + graph.dFS("Router1"));
    }
}
