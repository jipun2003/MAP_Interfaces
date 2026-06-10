import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class ProductManagement {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> products = new LinkedHashMap<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== Product Management =====");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Display All Products");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();
                    products.put(id, name);
                    System.out.println("Product added successfully.");
                    break;
                case 2:
                    System.out.print("Enter Product ID to remove: ");
                    int removeId = sc.nextInt();
                    if (products.remove(removeId) != null) {
                        System.out.println("Product removed successfully.");
                    } else {
                        System.out.println("Product ID not found.");
                    }
                    break;
                case 3:
                    System.out.println("\nProduct List (Insertion Order):");
                    if (products.isEmpty()) {
                        System.out.println("No products available.");
                    } else {
                        for (Map.Entry<Integer, String> entry : products.entrySet()) {
                            System.out.println("Product ID: " + entry.getKey()
                                    + ", Product Name: " + entry.getValue());
                        }
                    }
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}