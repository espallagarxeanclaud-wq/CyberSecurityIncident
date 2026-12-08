import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class NetworkManager {
    private static final NetworkGraph graph = new NetworkGraph();
    private static final Map<String, Device> devices = new HashMap<>();

    public static void run(Scanner scanner) {
        int choice;

        do {
            System.out.println("\n===== NETWORK MANAGEMENT =====");
            System.out.println("1. Add Device");
            System.out.println("2. Add Connection");
            System.out.println("3. View Devices");
            System.out.println("4. View Device Connections");
            System.out.println("5. Run BFS");
            System.out.println("6. Run DFS");
            System.out.println("7. Find Affected Devices");
            System.out.println("8. Back to Main Menu");
            System.out.print("Enter choice: ");

            choice = readInt(scanner);

            switch (choice) {
                case 1:
                    addDevice(scanner);
                    break;
                case 2:
                    addConnection(scanner);
                    break;
                case 3:
                    viewDevices();
                    break;
                case 4:
                    viewConnections(scanner);
                    break;
                case 5:
                    printTraversal("BFS", graph.breadthFirstSearch(readText(scanner, "Enter starting Device ID: ")));
                    break;
                case 6:
                    printTraversal("DFS", graph.depthFirstSearch(readText(scanner, "Enter starting Device ID: ")));
                    break;
                case 7:
                    printTraversal("Affected devices",
                            graph.breadthFirstSearch(readText(scanner, "Enter compromised Device ID: ")));
                    break;
                case 8:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 8);
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next();
            System.out.print("Enter choice: ");
        }

        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static String readText(Scanner scanner, String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    private static void addDevice(Scanner scanner) {
        try {
            Device device = new Device(
                    readText(scanner, "Enter Device ID: "),
                    readText(scanner, "Enter Device Type: "),
                    readText(scanner, "Enter IP Address: ")
            );

            if (devices.containsKey(device.getDeviceId())) {
                System.out.println("A device with this ID already exists.");
                return;
            }

            graph.addDevice(device.getDeviceId());
            devices.put(device.getDeviceId(), device);
            System.out.println("Device added successfully.");

        } catch (IllegalArgumentException error) {
            System.out.println("Error: " + error.getMessage());
        }
    }

    private static void addConnection(Scanner scanner) {
        String first = readText(scanner, "Enter first Device ID: ").trim();
        String second = readText(scanner, "Enter second Device ID: ").trim();

        if (!devices.containsKey(first) || !devices.containsKey(second)) {
            System.out.println("Both devices must be registered first.");
            return;
        }

        try {
            graph.addConnection(first, second);
            System.out.println("Connection added successfully.");
        } catch (IllegalArgumentException error) {
            System.out.println("Error: " + error.getMessage());
        }
    }

    private static void viewDevices() {
        if (devices.isEmpty()) {
            System.out.println("No devices registered.");
            return;
        }

        for (Device device : devices.values()) {
            System.out.println(device);
        }
    }

    private static void viewConnections(Scanner scanner) {
        String deviceId = readText(scanner, "Enter Device ID: ");

        if (!graph.hasDevice(deviceId)) {
            System.out.println("Device not found.");
            return;
        }

        System.out.println("Connections: " + graph.getConnections(deviceId));
    }

    private static void printTraversal(String label, List<String> result) {
        if (result.isEmpty()) {
            System.out.println("Device not found. No traversal performed.");
        } else {
            System.out.println(label + ": " + result);
        }
    }
}
