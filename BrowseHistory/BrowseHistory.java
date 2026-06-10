import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class BrowseHistory {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> history = new LinkedHashMap<>();
        Scanner sc = new Scanner(System.in);
        int count = 1;
        while (true) {
            System.out.println("\n===== Browser History =====");
            System.out.println("1. Visit Website");
            System.out.println("2. Display History");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Website URL: ");
                    String url = sc.nextLine();
                    history.put(count++, url);
                    System.out.println("Website visited successfully.");
                    break;
                case 2:
                    System.out.println("\nBrowsing History:");
                    if (history.isEmpty()) {
                        System.out.println("No websites visited yet.");
                    } else {
                        for (Map.Entry<Integer, String> entry : history.entrySet()) {
                            System.out.println(entry.getKey() + ". " + entry.getValue());
                        }
                    }
                    break;
                case 3:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
