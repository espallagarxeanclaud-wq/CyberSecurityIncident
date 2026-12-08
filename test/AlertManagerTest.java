
import java.util.Scanner;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.ByteArrayInputStream;

public class AlertManagerTest {

    public static void main(String[] args) {

        System.out.println("===== ALERT MANAGER TEST =====");

        testAddAlert();
        testViewAlerts();
        testRemoveLatestAlert();
        testServeNextAlert();
        testProcessPriorityAlert();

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

    public static void runManager(String input) {

        Scanner scanner = new Scanner(
            new ByteArrayInputStream(input.getBytes())
        );

        AlertManager manager = new AlertManager(scanner);

        manager.showMenu();
    }
}
