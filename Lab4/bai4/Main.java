package Lab4.bai4;

import Lab4.bai1.model.Student;
import Lab4.bai4.exception.EmptyListException;
import Lab4.bai4.service.GenericManager;

public class Main {
    public static void main(String[] args) {
        GenericManager<Student> manager = new GenericManager<>();

        System.out.println("--- Truong hop 1: Danh sach rong ---");
        try {
            System.out.println("Phan tu dau: " + manager.getFirst());
        } catch (EmptyListException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n--- Truong hop 2: Da co du lieu ---");
        manager.add(new Student("SV01", "Nguyen Van An", 3.5));
        manager.add(new Student("SV02", "Tran Thi Binh", 3.8));
        manager.add(new Student("SV03", "Le Hoang Cuong", 3.1));

        try {
            System.out.print("Phan tu dau tien: ");
            manager.getFirst().inThongTin();
            System.out.print("Phan tu cuoi cung: ");
            manager.getLast().inThongTin();
        } catch (EmptyListException e) {
            System.out.println(e.getMessage());
        }
    }
}
