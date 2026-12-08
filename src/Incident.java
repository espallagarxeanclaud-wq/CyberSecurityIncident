import java.util.ArrayList;
import java.util.Scanner;

public class Incident {
    Scanner sc = new Scanner(System.in);
    ArrayList<String[]> incidents = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== INCIDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Incident");
            System.out.println("2. View Incidents");
            System.out.println("3. Update Incident");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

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
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    static void createIncident() {

        String[] incident = new String[6];

        System.out.print("Enter Incident ID: ");
        incident[0] = sc.nextLine();

        System.out.print("Enter Incident Title: ");
        incident[1] = sc.nextLine();

        System.out.print("Enter Status: ");
        incident[2] = sc.nextLine();

        System.out.print("Enter Severity: ");
        incident[3] = sc.nextLine();

        System.out.print("Enter Assigned Analyst: ");
        incident[4] = sc.nextLine();

        System.out.print("Enter Timeline: ");
        incident[5] = sc.nextLine();

        incidents.add(incident);

        System.out.println("Incident created successfully!");
    }

    static void viewIncidents() {

        if (incidents.isEmpty()) {
            System.out.println("No incident records found.");
            return;
        }

        for (String[] incident : incidents) {
            System.out.println("\nIncident ID: " + incident[0]);
            System.out.println("Title: " + incident[1]);
            System.out.println("Status: " + incident[2]);
            System.out.println("Severity: " + incident[3]);
            System.out.println("Analyst: " + incident[4]);
            System.out.println("Timeline: " + incident[5]);
        }
    }

    static void updateIncident() {

        System.out.print("Enter Incident ID to update: ");
        String id = sc.nextLine();

        for (String[] incident : incidents) {
            if (incident[0].equals(id)) {

                System.out.print("Enter New Status: ");
                incident[2] = sc.nextLine();

                System.out.print("Enter New Severity: ");
                incident[3] = sc.nextLine();

                System.out.print("Enter New Analyst: ");
                incident[4] = sc.nextLine();

                System.out.print("Enter New Timeline: ");
                incident[5] = sc.nextLine();

                System.out.println("Incident updated successfully!");
                return;
            }
        }

        System.out.println("Incident not found.");
    }
}
          
        

      
    
