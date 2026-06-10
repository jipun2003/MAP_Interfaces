import java.util.Map;
import java.util.TreeMap;

public class EmployeeTreeMap {
    public static void main(String[] args) {
        TreeMap<Integer, String> employees = new TreeMap<>();
        employees.put(103, "Jipun");
        employees.put(101, "Amit");
        employees.put(105, "Akash");
        employees.put(102, "Soumiya");
        employees.put(104, "Ritik");
        System.out.println("Employee Records (Sorted by Employee ID):");
        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println("Employee ID: " + entry.getKey()
                    + ", Employee Name: " + entry.getValue());
        }
    }
}