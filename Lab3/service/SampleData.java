package service;

import model.StudentType;

import java.util.ArrayList;
import java.util.List;

public class SampleData {

    public static ArrayList<String> getSampleNames() {
        ArrayList<String> names = new ArrayList<>();
        names.add("Nguyen Van An");
        names.add("Tran Binh");
        names.add("Le Hoang Cuong");
        names.add("Pham Dung");
        names.add("Hoang Minh Em");
        names.add("Vu Giang");
        names.add("Dang Hai");
        names.add("Bui Khanh Linh");
        names.add("Do Minh");
        names.add("Ngo Quang Nam");
        return names;
    }

    public static List<model.Employee> getSampleEmployees() {
        List<model.Employee> employees = new ArrayList<>();
        employees.add(new model.Employee("NV01", "Anh Tuan", 18_000_000));
        employees.add(new model.Employee("NV02", "Binh Minh", 12_500_000));
        employees.add(new model.Employee("NV03", "An Nhien", 22_000_000));
        employees.add(new model.Employee("NV04", "Cuong Quoc", 15_000_000));
        employees.add(new model.Employee("NV05", "Dung Tien", 9_500_000));
        employees.add(new model.Employee("NV06", "anh Thu", 25_000_000));
        employees.add(new model.Employee("NV07", "Giang Son", 14_000_000));
        employees.add(new model.Employee("NV08", "Hoang Long", 30_000_000));
        return employees;
    }

    public static List<model.Student> getSampleStudents() {
        List<model.Student> students = new ArrayList<>();
        students.add(new model.Student("SV01", "Nguyen Van A", StudentType.REGULAR, 3.5));
        students.add(new model.Student("SV02", "Tran Thi B", StudentType.PART_TIME, 2.8));
        students.add(new model.Student("SV03", "John Doe", StudentType.INTERNATIONAL, 3.6));
        students.add(new model.Student("SV04", "Le Van C", StudentType.REGULAR, 3.9));
        students.add(new model.Student("SV05", "Jane Smith", StudentType.INTERNATIONAL, 3.1));
        students.add(new model.Student("SV06", "Pham Thi D", StudentType.PART_TIME, 3.3));
        students.add(new model.Student("SV07", "Alice Brown", StudentType.INTERNATIONAL, 3.8));
        students.add(new model.Student("SV08", "Hoang Van E", StudentType.REGULAR, 2.9));
        students.add(new model.Student("SV09", "Vu Thi F", StudentType.PART_TIME, 3.0));
        students.add(new model.Student("SV10", "Bob Wilson", StudentType.INTERNATIONAL, 3.4));
        return students;
    }
}
