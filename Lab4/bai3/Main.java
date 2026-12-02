package Lab4.bai3;

import Lab4.bai1.model.Student;
import Lab4.bai2.model.Employee;
import Lab4.bai3.service.GenericManager;

public class Main {
    public static void main(String[] args) {
        GenericManager<Student> studentManager = new GenericManager<>();
        studentManager.add(new Student("SV01", "Nguyen Van A", 3.6));
        studentManager.add(new Student("SV02", "Tran Thi B", 3.2));

        System.out.println("--- Danh sach Sinh vien (So luong: " + studentManager.size() + ") ---");
        studentManager.display();

        GenericManager<Employee> employeeManager = new GenericManager<>();
        employeeManager.add(new Employee("NV01", "Le Van C", 15_000_000));
        employeeManager.add(new Employee("NV02", "Pham Thi D", 20_000_000));

        System.out.println("\n--- Danh sach Nhan vien (So luong: " + employeeManager.size() + ") ---");
        employeeManager.display();
    }
}
