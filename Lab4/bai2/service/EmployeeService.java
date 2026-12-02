package Lab4.bai2.service;

import Lab4.bai2.exception.DuplicateEmployeeException;
import Lab4.bai2.exception.InvalidSalaryException;
import Lab4.bai2.model.Employee;
import java.util.ArrayList;
import java.util.List;

public class EmployeeService {
    private List<Employee> employees = new ArrayList<>();

    public void themNhanVien(Employee emp) throws DuplicateEmployeeException, InvalidSalaryException {
        for (Employee e : employees) {
            if (e.getId().equalsIgnoreCase(emp.getId())) {
                throw new DuplicateEmployeeException("Loi: Ma nhan vien '" + emp.getId() + "' da ton tai!");
            }
        }
        if (emp.getSalary() < 0) {
            throw new InvalidSalaryException("Loi: Luong nhan vien khong duoc nho hon 0!");
        }
        employees.add(emp);
    }

    public Employee timTheoMa(String id) {
        for (Employee e : employees) {
            if (e.getId().equalsIgnoreCase(id)) {
                return e;
            }
        }
        return null;
    }
}
