import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentHashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Display All Students");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); 
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    students.put(id, name);
                    System.out.println("Student added successfully.");
                    break;
                case 2:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = sc.nextInt();
                    if (students.containsKey(searchId)) {
                        System.out.println("Student Name: " + students.get(searchId));
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No student records available.");
                    } else {
                        System.out.println("\nStudent Records:");
                        for (Map.Entry<Integer, String> entry : students.entrySet()) {
                            System.out.println("ID: " + entry.getKey() +
                                               ", Name: " + entry.getValue());
                        }
                    }
                    break;
                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = sc.nextInt();
                    if (students.remove(deleteId) != null) {
                        System.out.println("Student record deleted successfully.");
                    } else {
                        System.out.println("Student ID not found.");
                    }
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    sc.close();
                    System.exit(0);
                default:
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}