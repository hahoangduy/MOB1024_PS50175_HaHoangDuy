package bai5;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import service.SampleData;

public class Main {
    public static void main(String[] args) {
        List<model.Student> students = SampleData.getSampleStudents();

        System.out.println("--- 1. So luong sinh vien theo tung loai ---");
        Map<model.StudentType, Long> countByType = students.stream()
                .collect(Collectors.groupingBy(model.Student::getType, Collectors.counting()));
        countByType.forEach((type, count) -> System.out.println(type + ": " + count + " sinh vien"));

        System.out.println("\n--- 2. GPA trung binh theo tung loai ---");
        Map<model.StudentType, Double> avgGpaByType = students.stream()
                .collect(Collectors.groupingBy(model.Student::getType, Collectors.averagingDouble(model.Student::getGpa)));
        avgGpaByType.forEach((type, avg) -> System.out.printf("%s: %.2f%n", type, avg));

        System.out.println("\n--- 3. Loai sinh vien co GPA trung binh cao nhat ---");
        Optional<Map.Entry<model.StudentType, Double>> highestAvgType = avgGpaByType.entrySet().stream()
                .max(Map.Entry.comparingByValue());
        highestAvgType.ifPresent(entry ->
                System.out.printf("Loai sinh vien: %s (GPA trung binh: %.2f)%n", entry.getKey(), entry.getValue())
        );
    }
}
