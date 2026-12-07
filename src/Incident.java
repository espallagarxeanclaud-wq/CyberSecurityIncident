import java.util.ArrayList;
import java.util.Scanner;

  public class Incident{
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);

      do{
        System.out.println("INCIDENT MANAGEMENT");
        System.out.println("1. Create Incident");
        System.out.println("2. View Incident's");
        System.out.println("3. Update Incident");
        System.out.println("4. Exit");
        System.out.println("Enter choice: ");
          choice = sc.nextInt();
          sc.nextLine();

      swtich (choice){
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
            System.out.println("Exiting System");
            break;
        default:
            System.out.println("Invalid choice");
      }
    }while (choice != 4);
  }

    static void createIncident{
      String[] incident = new String[6];

      System.out.println("
        
          
        

      
    
