import java.util.Scanner;

public class app {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.println("\n=== Student Record Management ===");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.println("Add student function (to be implemented)");
                    break;
                case 2:
                    System.out.println("Delete student function (to be implemented)");
                    break;
                case 3:
                    System.out.println("Search student function (to be implemented)");
                    break;
                case 4:
                    System.out.println("Display students function (to be implemented)");
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 5);

        sc.close();
    }
}

