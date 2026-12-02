package Lab4.bai5.exception;

public class StudentNotFoundException extends Exception {
    private String studentId;

    public StudentNotFoundException(String studentId) {
        super("Khong tim thay sinh vien voi ma ID: " + studentId);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }
}
