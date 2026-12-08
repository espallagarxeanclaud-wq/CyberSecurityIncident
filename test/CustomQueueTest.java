public class CustomQueueTest {

    public static void main(String[] args) {

        CustomQueue queue = new CustomQueue(3);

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

        System.out.println("=== CUSTOM QUEUE TEST ===");

        // Test empty queue
        System.out.println("\nIs Empty: " + queue.isEmpty());

        // Test enqueue
        System.out.println("\n--- ENQUEUE TEST ---");
        queue.enqueue(alert1);
        queue.enqueue(alert2);
        queue.enqueue(alert3);

        // Test full queue
        System.out.println("\nIs Full: " + queue.isFull());

        // Test overflow
        queue.enqueue(alert4);

        // Test peek
        System.out.println("\n--- PEEK TEST ---");
        queue.peek().displayAlert();

        // Test dequeue
        System.out.println("\n--- DEQUEUE TEST ---");
        Alert removedAlert = queue.dequeue();
        removedAlert.displayAlert();

        // Test circular queue
        System.out.println("\n--- CIRCULAR QUEUE TEST ---");
        queue.enqueue(alert4);

        // Display remaining alerts
        queue.displayQueue();

        // Test count
        System.out.println("\nQueue Count: " + queue.getCount());

        // Test FIFO
        System.out.println("\n--- FIFO TEST ---");
        Alert nextAlert = queue.dequeue();
        nextAlert.displayAlert();
    }
}

