
import java.util.Scanner;
import java.io.ByteArrayInputStream;

public class AlertManagerTest {

    public static void main(String[] args) {

        System.out.println("===== ALERT MANAGER TEST =====");

        testAddAlert();
        testViewAlerts();
        testRemoveLatestAlert();
        testServeNextAlert();
        testProcessPriorityAlert();

        // Additional Tests
        testViewNextPriorityAlert();
        testEmptyStructures();
        testMultipleAlerts();
        testInvalidMenuChoice();

        System.out.println("\n===== TESTING COMPLETED =====");
    }

    public static void testAddAlert() {

        System.out.println("\nTest 1: Add Alert");

        String input = "1\n101\nTest Alert\nSecurity\nHigh\nTest Description\n7\n";

        runManager(input);
    }

    public static void testViewAlerts() {

        System.out.println("\nTest 2: View Alerts");

        String input = "1\n102\nNetwork Alert\nNetwork\nCritical\nNetwork Issue\n2\n7\n";

        runManager(input);
    }

    public static void testRemoveLatestAlert() {

        System.out.println("\nTest 3: Remove Latest Alert");

        String input = "1\n103\nMalware Alert\nMalware\nHigh\nMalware Detected\n3\n7\n";

        runManager(input);
    }

    public static void testServeNextAlert() {

        System.out.println("\nTest 4: Serve Next Alert");

        String input = "1\n104\nSystem Alert\nSystem\nMedium\nSystem Warning\n4\n7\n";

        runManager(input);
    }

    public static void testProcessPriorityAlert() {

        System.out.println("\nTest 5: Process Highest Priority Alert");

        String input = "1\n105\nCritical Alert\nSecurity\nCritical\nCritical Threat\n5\n7\n";

        runManager(input);
    }

    // Test viewing the next priority alert
    public static void testViewNextPriorityAlert() {

        System.out.println("\nTest 6: View Next Priority Alert");

        String input =
            "1\n106\nPriority Alert\nSecurity\nCritical\nPriority Test\n6\n7\n";

        runManager(input);
    }

    // Test operations when all structures are empty
    public static void testEmptyStructures() {

        System.out.println("\nTest 7: Empty Data Structures");

        String input = "2\n3\n4\n5\n6\n7\n";

        runManager(input);
    }

    // Test adding multiple alerts
    public static void testMultipleAlerts() {

        System.out.println("\nTest 8: Multiple Alerts");

        String input =
            "1\n107\nAlert One\nSecurity\nLow\nFirst Alert\n" +
            "1\n108\nAlert Two\nNetwork\nCritical\nSecond Alert\n" +
            "1\n109\nAlert Three\nMalware\nHigh\nThird Alert\n" +
            "2\n6\n7\n";

        runManager(input);
    }

    // Test invalid menu selection
    public static void testInvalidMenuChoice() {

        System.out.println("\nTest 9: Invalid Menu Choice");

        String input = "99\n7\n";

        runManager(input);
    }

    // Runs AlertManager using predefined input
    public static void runManager(String input) {

        Scanner scanner = new Scanner(
            new ByteArrayInputStream(input.getBytes())
        );

        AlertManager manager = new AlertManager(scanner);

        manager.showMenu();
    }
}
