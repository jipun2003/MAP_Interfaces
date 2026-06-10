import java.util.HashMap;
import java.util.Map;

public class EmployeeSalary {
    public static void main(String[] args) {
        HashMap<Integer, Double> employees = new HashMap<>();
        employees.put(101, 35000.0);
        employees.put(102, 50000.0);
        employees.put(103, 45000.0);
        employees.put(104, 60000.0);
        System.out.println("Employee Records:");
        for (Map.Entry<Integer, Double> entry : employees.entrySet()) {
            System.out.println("Employee ID: " + entry.getKey() +
                               ", Salary: " + entry.getValue());
        }
        int highestSalaryEmpId = 0;
        double highestSalary = 0;
        for (Map.Entry<Integer, Double> entry : employees.entrySet()) {
            if (entry.getValue() > highestSalary) {
                highestSalary = entry.getValue();
                highestSalaryEmpId = entry.getKey();
            }
        }
        System.out.println("\nEmployee with Highest Salary:");
        System.out.println("Employee ID: " + highestSalaryEmpId);
        System.out.println("Salary: " + highestSalary);
    }
}