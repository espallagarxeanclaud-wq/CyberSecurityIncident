
import java.util.ArrayList;
import java.util.Scanner;

public class IncidentManager {

    private final Scanner sc;
    private final ArrayList<Incident> incidents = new ArrayList<>();
    private final BinarySearchTree incidentTree = new BinarySearchTree();

    public IncidentManager(Scanner scanner) {
        this.sc = scanner;
    }

    public void showMenu() {
        int choice;

        do {
            System.out.println("\n===== INCIDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Incident");
            System.out.println("2. View Incidents");
            System.out.println("3. Update Incident");
            System.out.println("4. Add Timeline Event");
            System.out.println("5. Search Incident by ID");
            System.out.println("6. Sort Incidents by Severity");
            System.out.println("7. Run Search Algorithm Demo");
            System.out.println("8. Back to Main Menu");
            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    createIncident();
                    break;
                case 2:
                    viewIncidents();
                    break;
                case 3:
                    updateIncident();
                    break;
                case 4:
                    addTimelineEvent();
                    break;
                case 5:
                    searchIncident();
                    break;
                case 6:
                    sortIncidentsBySeverity();
                    break;
                case 7:
                    runSearchAlgorithmDemo();
                    break;
                case 8:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 8);
    }

    // Allows IncidentManager to run independently if needed.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        IncidentManager manager = new IncidentManager(scanner);
        manager.showMenu();
    }

    private int readInt() {
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            sc.next();
            System.out.print("Enter choice: ");
        }

        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    private String readInput(String message) {
        System.out.print(message);
        return sc.nextLine();
    }

    private int readSeverity(String message) {
        while (true) {
            System.out.print(message);

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Severity must be a number.");
                sc.next();
                continue;
            }

            int severity = sc.nextInt();
            sc.nextLine();

            if (severity < 1 || severity > 5) {
                System.out.println("Severity must be between 1 and 5.");
                continue;
            }

            return severity;
        }
    }

    private Incident findIncidentById(String incidentId) {
        if (incidentId == null) {
            return null;
        }

        String cleanId = incidentId.trim();

        for (Incident incident : incidents) {
            if (incident.getIncidentId().equalsIgnoreCase(cleanId)) {
                return incident;
            }
        }

        return null;
    }

    private void createIncident() {
        try {
            String incidentId = readInput("Enter Incident ID: ");

            if (findIncidentById(incidentId) != null) {
                System.out.println("An incident with this ID already exists.");
                return;
            }

            String title = readInput("Enter Incident Title: ");
            String status = readInput("Enter Status: ");
            int severity = readSeverity("Enter Severity (1-5): ");
            String analyst = readInput("Enter Assigned Analyst: ");

            Incident incident = new Incident(
                    incidentId,
                    title,
                    status,
                    severity,
                    analyst
            );

            incidents.add(incident);
            incidentTree.insert(incident);

            System.out.println("Incident created successfully.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewIncidents() {
        if (incidents.isEmpty()) {
            System.out.println("No incident records found.");
            return;
        }

        for (Incident incident : incidents) {
            System.out.println("\n" + incident);
        }
    }

    private void updateIncident() {
        Incident incident = findIncidentById(
                readInput("Enter Incident ID to update: ")
        );

        if (incident == null) {
            System.out.println("Incident not found.");
            return;
        }

        try {
            String newStatus = readInput("Enter New Status: ");
            int newSeverity = readSeverity("Enter New Severity (1-5): ");
            String newAnalyst = readInput("Enter New Assigned Analyst: ");

            incident.setStatus(newStatus);
            incident.setSeverity(newSeverity);
            incident.setAssignedAnalyst(newAnalyst);

            System.out.println("Incident updated successfully.");

        } catch (IllegalArgumentException error) {
            System.out.println("Error: " + error.getMessage());
        }
    }

    private void addTimelineEvent() {
        Incident incident = findIncidentById(
                readInput("Enter Incident ID: ")
        );

        if (incident == null) {
            System.out.println("Incident not found.");
            return;
        }

        try {
            String date = readInput("Enter Event Date (YYYY-MM-DD): ");
            String event = readInput("Enter Event Description: ");

            incident.addTimelineEvent(date, event);

            System.out.println("Timeline event added successfully.");

        } catch (IllegalArgumentException error) {
            System.out.println("Error: " + error.getMessage());
        }
    }

    private void searchIncident() {
        Incident incident = findIncidentById(
                readInput("Enter Incident ID to search: ")
        );

        if (incident == null) {
            System.out.println("Incident not found.");
        } else {
            System.out.println("\n" + incident);
        }
    }

    private void sortIncidentsBySeverity() {
        if (incidents.isEmpty()) {
            System.out.println("No incident records found.");
            return;
        }

        SortAlgorithms.quickSortBySeverity(
                incidents, 0, incidents.size() - 1
        );

        System.out.println("Incidents sorted by severity from highest to lowest.");

        for (Incident incident : incidents) {
            System.out.println("ID: " + incident.getIncidentId()
                    + " | Severity: " + incident.getSeverity()
                    + " | Title: " + incident.getTitle());
        }
    }

    private void runSearchAlgorithmDemo() {
        if (incidents.isEmpty()) {
            System.out.println("No incident records found.");
            return;
        }

        String targetId = readInput("Enter Incident ID to search: ");

        int result = SearchAlgorithms.sequentialSearchByIncidentId(
                incidents, targetId
        );

        if (result == -1) {
            System.out.println("Incident not found using sequential search.");
        } else {
            System.out.println("Incident found using sequential search at index "
                    + result + ".");
        }
    }
}
