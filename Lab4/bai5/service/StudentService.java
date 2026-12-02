package Lab4.bai5.service;

import Lab4.bai1.model.Student;
import Lab4.bai5.exception.StudentNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public Student findById(String id) throws StudentNotFoundException {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        throw new StudentNotFoundException(id);
    }

    public void deleteById(String id) throws StudentNotFoundException {
        Student s = findById(id);
        students.remove(s);
    }
}
