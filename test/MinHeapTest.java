public class MinHeapTest {

    public static void main(String[] args) {

        MinHeap heap = new MinHeap(4);

        Alert alert1 = new Alert(101, "Suspicious Login",
                "Unauthorized Access", "High",
                "Multiple failed login attempts.", "Pending");

        Alert alert2 = new Alert(102, "Malware Detection",
                "Malware", "Critical",
                "Malicious file detected.", "Pending");

        Alert alert3 = new Alert(103, "Network Intrusion",
                "Network Attack", "Medium",
                "Unusual network activity detected.", "Pending");

        Alert alert4 = new Alert(104, "Phishing Attempt",
                "Phishing", "Low",
                "Suspicious email detected.", "Pending");

        System.out.println("=== MIN HEAP TEST ===");

        // Test empty heap
        System.out.println("\nIs Empty: " + heap.isEmpty());

        // Test insert
        System.out.println("\n--- INSERT TEST ---");
        heap.insert(alert1);
        heap.insert(alert2);
        heap.insert(alert3);
        heap.insert(alert4);

        // Test full heap
        System.out.println("\nIs Full: " + heap.isFull());

        // Test overflow
        heap.insert(alert1);

        // Test peek
        System.out.println("\n--- PEEK TEST ---");
        heap.peek().displayAlert();

        // Test extract minimum
        System.out.println("\n--- EXTRACT MIN TEST ---");
        Alert removedAlert = heap.extractMin();
        removedAlert.displayAlert();

        // Display remaining heap
        System.out.println("\n--- DISPLAY HEAP TEST ---");
        heap.displayHeap();

        // Test size
        System.out.println("\nHeap Size: " + heap.getSize());

        // Test priority ordering
        System.out.println("\n--- PRIORITY ORDER TEST ---");

        while (!heap.isEmpty()) {
            Alert nextAlert = heap.extractMin();
            System.out.println("Selected: " + nextAlert.getAlertName()
                    + " | Severity: " + nextAlert.getSeverity());
        }

        // Test empty extraction
        System.out.println("\n--- EMPTY HEAP TEST ---");
        heap.extractMin();
    }
}
