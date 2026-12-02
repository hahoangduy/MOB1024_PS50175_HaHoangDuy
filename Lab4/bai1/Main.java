package Lab4.bai1;

import Lab4.bai1.model.Student;
import Lab4.bai1.service.StudentService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n=== QUAN LY SINH VIEN (BAI 1) ===");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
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
                        System.out.print("Nhap GPA: ");
                        double gpa = Double.parseDouble(scanner.nextLine());

                        service.themSinhVien(new Student(id, name, gpa));
                        System.out.println("Them sinh vien thanh cong!");
                    } catch (NumberFormatException e) {
                        System.out.println("Loi nhap lieu: GPA phai la mot so thuc!");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "2":
                    service.hienThiDanhSach();
                    break;
                case "0":
                    System.out.println("Ket thuc chuong trinh.");
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
