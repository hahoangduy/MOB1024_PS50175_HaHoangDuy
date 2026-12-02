import Model.Student;
import service.StudentService;

public class App {
    public static void main(String[] args) throws Exception {
        StudentService studentService = new StudentService();

        studentService.addStudent(new Student("1001", "Nguyen Van A", 3.5));
        studentService.addStudent(new Student("1002", "Nguyen Van B", 3.0));
        studentService.addStudent(new Student("1002", "Nguyen Van B", 3.0));
        System.out.println("Danh sach sinh vien sau khi them: ");
        studentService.displayStudents();

        System.out.println("Danh sach sau khi xoa: ");
        studentService.deleteStudent("1001");
        studentService.displayStudents();

        System.out.println("Danh sach sau khi cap nhat: ");
        studentService.updateStudent("1002", "Nguyen Van C", 3.8);
        studentService.displayStudents();
    }
}
