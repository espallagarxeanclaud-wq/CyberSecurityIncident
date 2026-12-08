
import java.util.Scanner;

public class NetworkTestManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== CYBERSECURITY INCIDENT AND NETWORK INVESTIGATION TRACKER =====");
            System.out.println("1. Network Management");
            System.out.println("2. Alert Management");
            System.out.println("3. Incident Management");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                System.out.print("Enter choice: ");
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    NetworkManager.run(scanner);
                    break;
                case 2:
                    System.out.println("Alert Management is not yet integrated.");
                    break;
                case 3:
                    System.out.println("Incident Management is not yet integrated.");
                    break;
                case 4:
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);
    }
}
