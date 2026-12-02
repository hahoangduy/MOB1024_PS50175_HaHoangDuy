package Lab4.bai1.service;

import java.util.ArrayList;
import java.util.List;
import Lab4.bai1.model.Student;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void themSinhVien(Student student) {
        if (student.getId() == null || student.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Loi: Ma sinh vien (id) khong duoc de trong!");
        }
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Loi: Ten sinh vien (name) khong duoc de trong!");
        }
        if (student.getGpa() < 0 || student.getGpa() > 4) {
            throw new IllegalArgumentException("Loi: GPA phai nam trong khoang tu 0.0 den 4.0!");
        }
        students.add(student);
    }

    public void hienThiDanhSach() {
        if (students.isEmpty()) {
            System.out.println("Danh sach sinh vien dang trong.");
            return;
        }
        for (Student s : students) {
            s.inThongTin();
        }
    }
}
