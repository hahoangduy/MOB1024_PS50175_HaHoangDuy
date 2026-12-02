package Lab4.bai5;

import Lab4.bai1.model.Student;
import Lab4.bai5.exception.StudentNotFoundException;
import Lab4.bai5.service.StudentService;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        service.addStudent(new Student("SV01", "Nguyen Van A", 3.7));
        service.addStudent(new Student("SV02", "Tran Thi B", 3.4));

        try {
            System.out.print("Tim SV01: ");
            service.findById("SV01").inThongTin();
        } catch (StudentNotFoundException e) {
            System.out.println("Loi: " + e.getMessage());
        }

        try {
            System.out.print("Tim SV99: ");
            service.findById("SV99").inThongTin();
        } catch (StudentNotFoundException e) {
            System.out.println("Bat ngoai le thanh cong -> " + e.getMessage());
            System.out.println("ID gay loi: " + e.getStudentId());
        }
    }
}
