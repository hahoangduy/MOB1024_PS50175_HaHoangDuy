package lab5.bai4.io;

import lab5.model.Student;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.StreamCorruptedException;
import java.util.ArrayList;
import java.util.List;

/**
 * Đọc file an toàn: phân biệt từng tình huống lỗi để báo cho người dùng.
 * Mọi method đều trả về danh sách (có thể rỗng) - KHÔNG BAO GIỜ làm dừng chương trình.
 */
public class SafeFileReader {

    /**
     * Đọc file nhị phân .dat chứa List<Student>.
     *
     * TODO (DEMO Bài 4): kiểm tra lần lượt
     *   - !file.exists()        -> "[!] File không tồn tại"
     *   - file.length() == 0    -> "[!] File rỗng"
     *   - đọc bằng ObjectInputStream, obj không phải List -> báo lỗi
     *   - catch StreamCorruptedException -> "Sai định dạng (không phải file đối tượng Java)"
     *   - catch EOFException             -> "File bị cắt cụt / thiếu dữ liệu"
     *   - catch ClassNotFoundException, IOException
     *   Hỏi SV: vì sao 2 catch đầu phải đặt TRƯỚC IOException?
     */
    public static List<Student> readBinary(String path) {
        File file = new File(path);
        if (!file.exists()) {
            System.out.println("[!] File không tồn tại: " + path);
            return new ArrayList<>();
        }
        if (file.length() == 0) {
            System.out.println("[!] File rỗng: " + path);
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (obj instanceof List<?>) {
                List<?> list = (List<?>) obj;
                // Kiểm tra xem tất cả phần tử có phải Student không
                for (Object item : list) {
                    if (!(item instanceof Student)) {
                        System.out.println("[!] File không chứa danh sách Student: " + path);
                        return new ArrayList<>();
                    }
                }
                return (List<Student>) list;
            } else {
                System.out.println("[!] File không chứa danh sách: " + path);
                return new ArrayList<>();
            }
        } catch (StreamCorruptedException e) {
            System.out.println("[!] Sai định dạng (không phải file đối tượng Java): " + path);
        } catch (EOFException e) {
            System.out.println("[!] File bị cắt cụt / thiếu dữ liệu: " + path);
        } catch (ClassNotFoundException e) {
            System.out.println("[!] Lỗi ClassNotFoundException: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("[!] Lỗi đọc file: " + e.getMessage());
        }
        System.out.println("   (readBinary() chưa cài đặt)");
        return new ArrayList<>();
    }

    /**
     * Đọc file văn bản, mỗi dòng: id,name,gpa.
     *
     * TODO (DEMO Bài 4):
     *   - Đọc bằng BufferedReader (UTF-8), đếm số dòng
     *   - Mỗi dòng split(","): thiếu cột / GPA không phải số -> BỎ QUA dòng đó, báo số dòng
     *     (try-catch NẰM TRONG vòng lặp để các dòng đúng vẫn được đọc)
     *   - catch FileNotFoundException, IOException
     */
    public static List<Student> readText(String path) {
        File file = new File(path);
        if (!file.exists()) {
            System.out.println("[!] File không tồn tại: " + path);
            return new ArrayList<>();
        }
        if (file.length() == 0) {
            System.out.println("[!] File rỗng: " + path);
            return new ArrayList<>();
        }
        try (BufferedReader br = new BufferedReader(new java.io.FileReader(file, java.nio.charset.StandardCharsets.UTF_8))) {
            List<Student> students = new ArrayList<>();
            String line;
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split(",");
                if (parts.length != 3) {
                    System.out.println("[!] Dòng " + lineNumber + " thiếu cột: " + line);
                    continue;
                }
                try {
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    double gpa = Double.parseDouble(parts[2].trim());
                    students.add(new Student(id, name, gpa));
                } catch (NumberFormatException e) {
                    System.out.println("[!] Dòng " + lineNumber + " GPA không phải số: " + line);
                }
            }
            return students;
        } catch (IOException e) {
            System.out.println("[!] Lỗi đọc file: " + e.getMessage());
        }
        return new ArrayList<>();
    }
}
