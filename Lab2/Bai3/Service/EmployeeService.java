package Bai3.Service;

import java.util.ArrayList;
import java.util.List;

import Bai3.Model.Employee;

public class EmployeeService {
    List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        for (Employee emp : employees) {
            if (emp.getId().equals(employee.getId())) {
                System.out.println("Employee with ID " + employee.getId() + " already exists.");
                return;
            }
        }
        employees.add(employee);
    }

    public void displayEmployees() {
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }

    public Employee findEmployeeById(String id) {
        for (Employee employee : employees) {
            if (employee.getId().equals(id)) {
                return employee;
            }
        }
        return null;
    }

    public void updateSalary(String id, double newSalary) {
        Employee employee = findEmployeeById(id);
        if (employee != null) {
            employee.setSalary(newSalary);
            System.out.println("Salary updated for employee with ID " + id);
        } else {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }
}
