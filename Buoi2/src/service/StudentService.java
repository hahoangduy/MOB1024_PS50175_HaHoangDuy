package Buoi2.src.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import Buoi2.src.Model.Student;

public class StudentService {
    List<Student> students = new ArrayList<>();
    Set<String> studentIds = new HashSet();

    public boolean addStudent(Student student) {
        String id = student.getId();
        if (studentIds.contains(id)) {
            return false;
        }
        else {
            students.add(student);
            studentIds.add(id);
            return true;
        }
    }

    public boolean updateStudent(String id, String name, double gpa) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                student.setName(name);
                student.setGpa(gpa);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                students.remove(student);
                studentIds.remove(student.getId());
                return true;
            }
        }
        return false;
    }

    public Student findByStudentID(String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;               
            }
        }
            return null;
    }
    public void displayStudents() {
        for (Student student : students) {
            System.out.println(student);
        }
    }

    
}
