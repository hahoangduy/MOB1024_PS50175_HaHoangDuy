package bai1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import service.SampleData;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> sampleDataList = SampleData.getSampleNames();
        System.out.println("--- 1. Danh sach ten ban dau ---");
        sampleDataList.forEach(name -> System.out.println(name));


        System.out.println("\n--- 2. Cac ten co do dai > 5 ---");
        Predicate<String> lengthGreaterThan5 = name -> name.length() > 5;
        sampleDataList.forEach(name -> {
            if (lengthGreaterThan5.test(name)) {
                System.out.println(name + " (do dai: " + name.length() + ")");
            }
        });

        System.out.println("\n--- 3. Sap xep ten theo thu tu A-Z ---");
        List<String> sortedAZ = new ArrayList<>(sampleDataList);
        sortedAZ.sort((s1, s2) -> s1.compareToIgnoreCase(s2));
        sortedAZ.forEach(name -> System.out.println(name));

        System.out.println("\n--- 4. Sap xep theo do dai ten (tang dan) ---");
        List<String> sortedByLength = new ArrayList<>(sampleDataList);
        Comparator<String> lengthComparator = (s1, s2) -> Integer.compare(s1.length(), s2.length());
        sortedByLength.sort(lengthComparator);
        sortedByLength.forEach(name -> System.out.println(name + " (do dai: " + name.length() + ")"));
    }
}
