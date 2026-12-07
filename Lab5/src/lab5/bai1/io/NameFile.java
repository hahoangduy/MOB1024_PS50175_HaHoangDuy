package lab5.bai1.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/** Bài 1 – Ghi/đọc file văn bản bằng Character Stream (BufferedWriter / BufferedReader). */
public class NameFile {

    /** Ghi mỗi tên một dòng. Trả về true nếu ghi được.*/
    public static boolean write(String path, List<String> names) {
        File parent = new File(path).getParentFile();
        if (parent != null) {
            parent.mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path, StandardCharsets.UTF_8))) {
            for (String name: names) {
                bw.write(name);
                bw.newLine();
            }
            return true;
        }catch(IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());   
            return false; 
        }
    }

    /**
     * Đọc từng dòng của file. Lỗi thì báo và trả về danh sách rỗng.
     *
     * TODO (DEMO Bài 1):
     *   1. try-with-resources: new BufferedReader(new FileReader(path, StandardCharsets.UTF_8))
     *   2. while ((line = br.readLine()) != null) lines.add(line);   // null = hết file
     *   3. catch IOException -> in "Lỗi đọc file: ..."
     */
    public static List<String> read(String path) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }catch (IOException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
        return lines;
    }
}
