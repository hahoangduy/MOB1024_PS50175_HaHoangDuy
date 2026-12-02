package Lab4.bai2;

import Lab4.bai2.exception.DuplicateEmployeeException;
import Lab4.bai2.exception.InvalidSalaryException;
import Lab4.bai2.model.Employee;
import Lab4.bai2.service.EmployeeService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println("\n=== QUAN LY NHAN VIEN (BAI 2) ===");
            System.out.println("1. Them nhan vien");
            System.out.println("2. Tim nhan vien theo ma");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    try {
                        System.out.print("Nhap ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Nhap Ten: ");
                        String name = scanner.nextLine();
                        System.out.print("Nhap Luong: ");
                        double salary = Double.parseDouble(scanner.nextLine());

                        service.themNhanVien(new Employee(id, name, salary));
                        System.out.println("Them nhan vien thanh cong!");
                    } catch (NumberFormatException e) {
                        System.out.println("Loi nhap lieu: Luong phai la so!");
                    } catch (DuplicateEmployeeException | InvalidSalaryException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "2":
                    System.out.print("Nhap ma nhan vien can tim: ");
                    String searchId = scanner.nextLine();
                    Employee found = service.timTheoMa(searchId);
                    if (found != null) {
                        found.inThongTin();
                    } else {
                        System.out.println("Khong tim thay nhan vien co ma: " + searchId);
                    }
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
