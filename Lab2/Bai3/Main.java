package Bai3;

import java.util.Scanner;

import Bai3.Service.EmployeeService;
import Bai3.Model.Employee;

public class Main {
    public static void main(String[] args) {
        EmployeeService employeeService = new EmployeeService();
        int choice;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Update Employee Salary");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Employee Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Employee Salary: ");
                    double salary = scanner.nextDouble();
                    employeeService.addEmployee(new Employee(id, name, salary));
                    break;
                case 2:
                    employeeService.displayEmployees();
                    break;
                case 3:
                    System.out.print("Enter Employee ID to update salary: ");
                    String updateId = scanner.nextLine();
                    System.out.print("Enter new salary: ");
                    double newSalary = scanner.nextDouble();
                    employeeService.updateSalary(updateId, newSalary);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);
    }    
}
