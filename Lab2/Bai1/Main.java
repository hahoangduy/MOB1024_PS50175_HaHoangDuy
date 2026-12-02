package Bai1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student("S001", "Alice", StudentType.REGULAR));
        students.add(new Student("S002", "Bob", StudentType.PART_TIME));
        students.add(new Student("S003", "Charlie", StudentType.INTERNATIONAL));
        students.add(new Student("S004", "David", StudentType.REGULAR));
        students.add(new Student("S005", "Eve", StudentType.PART_TIME));
        students.add(new Student("S006", "Frank", StudentType.INTERNATIONAL));

        System.out.println("List of Students:");
        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("\nStudents by Type:");
        for (StudentType type : StudentType.values()) {
            System.out.println("\n" + type + ":");
            for (Student student : students) {
                if (student.getType() == type) {
                    System.out.println("  " + student);
                }
            }
        }

        int countR = 0;
        int countP = 0;
        int countI = 0;
        for (Student student : students) {
            if (student.getType() == StudentType.REGULAR) {
                countR++;
            } else if (student.getType() == StudentType.PART_TIME) {
                countP++;
            } else if (student.getType() == StudentType.INTERNATIONAL) {
                countI++;
            }
        }
        System.out.println("\nCount by Type:");
        System.out.println("Regular: " + countR);
        System.out.println("Part-time: " + countP);
        System.out.println("International: " + countI);
    }
}
