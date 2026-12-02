package bai3;

import model.Employee;
import service.SampleData;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = SampleData.getSampleEmployees();

        double totalSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();

        double averageSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        Optional<Employee> highestPaidEmp = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary));

        System.out.println("=========================================");
        System.out.println("       THONG KE LUONG NHAN VIEN          ");
        System.out.println("=========================================");
        System.out.printf("Tong luong tat ca nhan vien : %,.0f VND%n", totalSalary);
        System.out.printf("Luong trung binh            : %,.0f VND%n", averageSalary);
        if (highestPaidEmp.isPresent()) {
            System.out.println("Nhan vien luong cao nhat    : " + highestPaidEmp.get());
        } else {
            System.out.println("Nhan vien luong cao nhat    : Khong co du lieu");
        }
        System.out.println("=========================================");
    }
}
