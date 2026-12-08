import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AlertManager alertManager = new AlertManager(scanner);
        IncidentManager incidentManager = new IncidentManager(scanner);

        int choice;

        do {
            System.out.println("\n==========================================");
            System.out.println(" CYBERSECURITY INCIDENT MANAGEMENT SYSTEM");
            System.out.println("==========================================");
            System.out.println("1. Network Management");
            System.out.println("2. Alert Management");
            System.out.println("3. Incident Management");
            System.out.println("4. Exit System");
            System.out.println("==========================================");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                System.out.print("Enter your choice: ");
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    NetworkManager.run(scanner);
                    break;

                case 2:
                    alertManager.showMenu();
                    break;

                case 3:
                    incidentManager.showMenu();
                    break;

                case 4:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);

        scanner.close();
    }
}
