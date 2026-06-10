import java.util.Map;
import java.util.TreeMap;

public class StudentMarks {
    public static void main(String[] args) {
        TreeMap<Integer, Integer> students = new TreeMap<>();
        students.put(103, 78);
        students.put(101, 85);
        students.put(105, 92);
        students.put(102, 67);
        students.put(104, 88);
        int highestMarks = Integer.MIN_VALUE;
        int lowestMarks = Integer.MAX_VALUE;
        int totalMarks = 0;
        System.out.println("Student Records (Sorted by Roll Number):");
        for (Map.Entry<Integer, Integer> entry : students.entrySet()) {
            int marks = entry.getValue();
            System.out.println("Roll No: " + entry.getKey()
                    + ", Marks: " + marks);
            if (marks > highestMarks) {
                highestMarks = marks;
            }
            if (marks < lowestMarks) {
                lowestMarks = marks;
            }
            totalMarks += marks;
        }
        double averageMarks = (double) totalMarks / students.size();
        System.out.println("\nHighest Marks: " + highestMarks);
        System.out.println("Lowest Marks: " + lowestMarks);
        System.out.println("Average Marks: " + averageMarks);
    }
}