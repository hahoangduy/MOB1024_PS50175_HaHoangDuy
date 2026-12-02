package bai4;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import service.SampleData;

public class Main {
    public static void main(String[] args) {
        List<model.Student> students = SampleData.getSampleStudents();

        System.out.println("--- 1. Sinh vien INTERNATIONAL co GPA >= 3.2 ---");
        List<model.Student> internationalTop = students.stream()
                .filter(s -> s.getType() == model.StudentType.INTERNATIONAL && s.getGpa() >= 3.2)
                .collect(Collectors.toList());
        internationalTop.forEach(System.out::println);

        System.out.println("\n--- 2. Top 3 sinh vien co GPA cao nhat ---");
        List<model.Student> top3Students = students.stream()
                .sorted(Comparator.comparingDouble(model.Student::getGpa).reversed())
                .limit(3)
                .collect(Collectors.toList());
        top3Students.forEach(System.out::println);

        System.out.println("\n--- 3. Danh sach ten sinh vien PART_TIME ---");
        List<String> partTimeNames = students.stream()
                .filter(s -> s.getType() == model.StudentType.PART_TIME)
                .map(model.Student::getName)
                .collect(Collectors.toList());
        System.out.println(partTimeNames);
    }
}
