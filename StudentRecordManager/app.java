import java.util.Scanner;
import java.util.Stack;

public class app {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentLinkedList list = new StudentLinkedList();
        Stack<Student> deletedStack = new Stack<>();

        int choice;

        do {
            System.out.println("\n=== Student Record Management ===");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Undo Delete");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();

                    // Create Student object correctly
                    Student s = new Student(id, name, age, grade);
                    list.addStudent(s);
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.print("Enter ID to delete: ");
                    int delId = sc.nextInt();
                    sc.nextLine();

                    Student removed = list.deleteStudent(delId);
                    if (removed != null) {
                        deletedStack.push(removed); // save for undo
                        System.out.println("Student deleted!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    if (!deletedStack.isEmpty()) {
                        Student undo = deletedStack.pop();
                        list.addStudent(undo); // restore student
                        System.out.println("Undo successful! Student restored.");
                    } else {
                        System.out.println("Nothing to undo!");
                    }
                    break;

                case 4:
                    list.displayStudents();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
