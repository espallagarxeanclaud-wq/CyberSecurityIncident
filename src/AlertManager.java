
import java.util.Scanner;

public class AlertManager {

    private Scanner scanner;

    private CustomStack alertStack;
    private CustomQueue alertQueue;
    private GreedyAlertSelector alertSelector;

    // Constructor
    public AlertManager(Scanner scanner) {

        this.scanner = scanner;

        alertStack = new CustomStack(100);
        alertQueue = new CustomQueue(100);
        alertSelector = new GreedyAlertSelector(100);
    }

    // Display Alert Management Menu
    public void showMenu() {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("       ALERT MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add New Alert");
            System.out.println("2. View Alerts");
            System.out.println("3. Remove Latest Alert (Stack)");
            System.out.println("4. Serve Next Alert (Queue)");
            System.out.println("5. Process Highest Priority Alert");
            System.out.println("6. View Next Priority Alert");
            System.out.println("7. Back to Main Menu");
            System.out.println("================================");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addNewAlert();
                    break;

                case 2:
                    viewAlerts();
                    break;

                case 3:
                    removeLatestAlert();
                    break;

                case 4:
                    serveNextAlert();
                    break;

                case 5:
                    processPriorityAlert();
                    break;

                case 6:
                    viewNextPriorityAlert();
                    break;

                case 7:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 7);
    }

    // Add a New Alert
    private void addNewAlert() {

        System.out.println("\n--- ADD NEW ALERT ---");

        System.out.print("Enter Alert ID: ");
        int alertID = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Alert Name: ");
        String alertName = scanner.nextLine();

        System.out.print("Enter Alert Type: ");
        String alertType = scanner.nextLine();

        String severity;

        do {
            System.out.print("Enter Severity (Critical/High/Medium/Low): ");
            severity = scanner.nextLine();

            if (!severity.equalsIgnoreCase("Critical") &&
                !severity.equalsIgnoreCase("High") &&
                !severity.equalsIgnoreCase("Medium") &&
                !severity.equalsIgnoreCase("Low")) {

                System.out.println("Invalid severity. Try again.");
            }

        } while (!severity.equalsIgnoreCase("Critical") &&
                 !severity.equalsIgnoreCase("High") &&
                 !severity.equalsIgnoreCase("Medium") &&
                 !severity.equalsIgnoreCase("Low"));

        System.out.print("Enter Description: ");
        String description = scanner.nextLine();

        String status = "Pending";

        Alert newAlert = new Alert(
            alertID,
            alertName,
            alertType,
            severity,
            description,
            status
        );

        alertStack.push(newAlert);
        alertQueue.enqueue(newAlert);
        alertSelector.addAlert(newAlert);

        System.out.println("\nAlert successfully added!");
    }

    // View All Alerts
    private void viewAlerts() {

        System.out.println("\n--- ALERT STACK ---");
        alertStack.displayStack();

        System.out.println("\n--- ALERT QUEUE ---");
        alertQueue.displayQueue();

        System.out.println("\n--- PRIORITY ALERTS ---");
        alertSelector.displayAlerts();
    }

    // Remove Latest Alert from Stack
    private void removeLatestAlert() {

        Alert removedAlert = alertStack.pop();

        if (removedAlert != null) {
            System.out.println("\nLatest alert removed:");
            removedAlert.displayAlert();
        }
    }

    // Serve Next Alert from Queue
    private void serveNextAlert() {

        Alert servedAlert = alertQueue.dequeue();

        if (servedAlert != null) {
            System.out.println("\nAlert served:");
            servedAlert.displayAlert();
        }
    }

    // Process Highest Priority Alert
    private void processPriorityAlert() {

        Alert selectedAlert = alertSelector.selectNextAlert();

        if (selectedAlert != null) {

            selectedAlert.setStatus("Processed");

            System.out.println("\nHighest priority alert selected:");
            selectedAlert.displayAlert();
        }
    }

    // View Next Priority Alert
    private void viewNextPriorityAlert() {

        Alert nextAlert = alertSelector.viewNextAlert();

        if (nextAlert != null) {

            System.out.println("\nNext alert to be processed:");
            nextAlert.displayAlert();
        }
    }
}

