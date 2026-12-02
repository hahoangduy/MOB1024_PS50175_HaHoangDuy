package bai2;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import model.Employee;

import service.SampleData;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = SampleData.getSampleEmployees();

        System.out.println("--- 1. Nhan vien co salary >= 15,000,000 ---");
        List<Employee> highSalaryEmps = employees.stream()
                .filter(emp -> emp.getSalary() >= 15_000_000)
                .collect(Collectors.toList());
        highSalaryEmps.forEach(System.out::println);

        System.out.println("\n--- 2. Nhan vien sap xep theo salary giam dan ---");
        List<Employee> sortedBySalaryDesc = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
        sortedBySalaryDesc.forEach(System.out::println);

        System.out.println("\n--- 3. Danh sach ten nhan vien ---");
        List<String> employeeNames = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());
        System.out.println(employeeNames);

        System.out.println("\n--- 4. So nhan vien co ten bat dau bang chu 'A' ---");
        long countA = employees.stream()
                .filter(emp -> emp.getName() != null && emp.getName().toUpperCase().startsWith("A"))
                .count();
        System.out.println("So luong: " + countA);
    }
}
