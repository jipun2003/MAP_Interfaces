import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentAttendance {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> attendance = new LinkedHashMap<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.print("Enter Roll Number: ");
            int rollNo = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Attendance Status (Present/Absent): ");
            String status = sc.nextLine();
            attendance.put(rollNo, status);
        }
        System.out.println("\nAttendance Records:");
        for (Map.Entry<Integer, String> entry : attendance.entrySet()) {
            System.out.println("Roll No: " + entry.getKey() +
                               " | Status: " + entry.getValue());
        }
        sc.close();
    }
}