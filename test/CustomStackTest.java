public class CustomStackTest {

    public static void main(String[] args) {

        CustomStack stack = new CustomStack(3);

        Alert alert1 = new Alert(101, "Suspicious Login",
                "Unauthorized Access", "High",
                "Multiple failed login attempts.", "Pending");

        Alert alert2 = new Alert(102, "Malware Detection",
                "Malware", "Critical",
                "Malicious file detected.", "Pending");

        Alert alert3 = new Alert(103, "Network Intrusion",
                "Network Attack", "Medium",
                "Unusual network activity detected.", "Pending");

        System.out.println("=== CUSTOM STACK TEST ===");

        // Test empty stack
        System.out.println("\nIs Empty: " + stack.isEmpty());

        // Test push
        System.out.println("\n--- PUSH TEST ---");
        stack.push(alert1);
        stack.push(alert2);
        stack.push(alert3);

        // Test full stack
        System.out.println("\nIs Full: " + stack.isFull());

        // Test overflow
        stack.push(alert1);

        // Test peek
        System.out.println("\n--- PEEK TEST ---");
        stack.peek().displayAlert();

        // Test pop
        System.out.println("\n--- POP TEST ---");
        Alert removedAlert = stack.pop();
        removedAlert.displayAlert();

        // Display remaining alerts
        System.out.println("\n--- DISPLAY TEST ---");
        stack.displayStack();

        // Test remaining count through empty check
        System.out.println("\nIs Empty: " + stack.isEmpty());
    }
}

