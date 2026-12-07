package repository;

import entity.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import connect.DBConnect;

/**
 * Bài 3 – Repository: nơi DUY NHẤT chứa câu SQL cho bảng student.
 * Main chỉ gọi method, không viết SQL.
 *
 * Khuôn chung cho mọi method (code mẫu getAll ở dưới, các method khác làm theo):
 *   ① String sql = "... ? ...";                    chỗ dữ liệu người dùng nhập -> dấu ?
 *   ② try (Connection conn = DBConnect.getConnection();
 *   ③      PreparedStatement ps = conn.prepareStatement(sql)) {
 *   ④     ps.setXxx(1, ...);                        dấu ? đếm từ 1
 *   ⑤     SELECT -> ps.executeQuery() -> ResultSet  |  INSERT/UPDATE/DELETE -> ps.executeUpdate() -> int
 *   ⑥ } catch (SQLException e) { in lỗi }           try-with-resources tự đóng rs -> ps -> conn
 *
 * Import cần thêm khi code: connect.DBConnect, java.sql.Connection, java.sql.PreparedStatement, java.sql.Types
 */
public class StudentRepository {

    /**
     * Chuyển 1 dòng ResultSet -> 1 đối tượng Student (dùng lại ở nhiều method).
     *
     * TODO (DEMO Bài 3 – bước 1):
     *   return new Student(rs.getInt("student_id"), rs.getString("student_name"),
     *                      rs.getString("gender"), rs.getObject("gpa", Double.class));
     *   Hỏi SV: vì sao không dùng rs.getDouble("gpa")?  (cột NULL -> getDouble trả 0.0, sai nghĩa)
     */
    private Student mapRow(ResultSet rs) throws SQLException {
        return new Student(
            rs.getInt("student_id"),
            rs.getString("student_name"),
            rs.getString("gender"),
            rs.getObject("gpa", Double.class));
    }

    /**
     * Bài 3 – Lấy toàn bộ sinh viên.
     *
     * TODO (DEMO Bài 3 – bước 2):
     *   String sql = "SELECT student_id, student_name, gender, gpa FROM student ORDER BY student_id";
     *   try (Connection conn = DBConnect.getConnection();
     *        PreparedStatement ps = conn.prepareStatement(sql);
     *        ResultSet rs = ps.executeQuery()) {
     *       while (rs.next()) list.add(mapRow(rs));      // con trỏ bắt đầu TRƯỚC dòng đầu tiên
     *   } catch (SQLException e) { System.out.println("Lỗi truy vấn danh sách sinh viên: " + e.getMessage()); }
     */
    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT student_id, student_name, gender, gpa FROM student ORDER BY student_id";

        try (Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi truy vấn danh sách sinh viên: " + e.getMessage());
        }
        return list;
    }

    /**
     * TODO (DEMO Bài 3 – bước 3): SELECT ... WHERE student_id = ?
     *   ps.setInt(1, id);  try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return mapRow(rs); }
     *   Không tìm thấy -> return null.
     */
    public Student getById(int id) {
        String sql = "SELECT student_id, student_name, gender, gpa FROM student WHERE student_id = ?";
        try (Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1,id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return mapRow(rs);
                    }
                }
            } catch (SQLException e) {
                System.out.println("Lỗi tìm sinh viên: " + e.getMessage());
            }
        return null;
    }

    /**
     * Thêm mới. Trả về id vừa được CSDL sinh ra, hoặc -1 nếu lỗi.
     *
     * TODO (DEMO Bài 3 – bước 3):
     *   1. sql = "INSERT INTO student (student_name, gender, gpa) VALUES (?, ?, ?)"
     *   2. conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)
     *   3. setString(1, ...), setString(2, ...)
     *      gpa có thể null -> if (s.getGpa() == null) ps.setNull(3, Types.DOUBLE); else ps.setDouble(3, s.getGpa());
     *   4. if (ps.executeUpdate() > 0) -> ps.getGeneratedKeys() -> keys.getInt(1) -> s.setStudentId(newId)
     *   5. catch SQLException: Main thử thêm GPA = 5 -> bị CHECK (gpa >= 0 AND gpa <= 4.0) chặn, lỗi in ra ở đây
     *      (MySQL 8.0.16+ / MariaDB 10.2+ mới thật sự kiểm tra CHECK; bản cũ hơn bỏ qua -> thêm được GPA 5)
     */
    public int insert(Student s) {
        String sql = "INSERT INTO student (student_name, gender, gpa) VALUES (?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, s.getStudentName());
                ps.setString(2, s.getGender());
                if (s.getGpa() == null) {
                    ps.setNull(3, Types.FLOAT);
                }else {
                    ps.setDouble(3, s.getGpa());
                }
                if (ps.executeUpdate() > 0) {
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) {
                            int newId = keys.getInt(1);
                            s.setStudentId(newId);
                            return newId;
                        }
                    }
                }
            } catch (SQLException e) {
                System.out.println("Lỗi thêm sinh viên: " + e.getMessage());
            }
        return -1;
    }

    /**
     * TODO (DEMO Bài 3 – bước 3):
     *   sql = "UPDATE student SET student_name = ?, gender = ?, gpa = ? WHERE student_id = ?"
     *   ps.setObject(3, s.getGpa(), Types.DOUBLE);   // setObject xử lý được cả null, không cần if
     *   ps.setInt(4, s.getStudentId());              // id ở WHERE là dấu ? CUỐI CÙNG
     *   return ps.executeUpdate() > 0;               // số dòng bị ảnh hưởng; id không tồn tại -> 0, KHÔNG lỗi
     */
    public boolean update(Student s) {
        String sql = "UPDATE student SET student_name = ?, gender = ?, gpa = ? WHERE student_id = ?";
        try (Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, s.getStudentName());
                ps.setString(2, s.getGender());
                ps.setObject(3, s.getGpa(), Types.FLOAT);
                ps.setInt(4, s.getStudentId());
                return ps.executeUpdate() > 0;
            } catch (SQLException e) {
                System.out.println("Lỗi cập nhập sinh viên: " + e.getMessage());
                return false;
            }
    }

    /**
     * TODO (DEMO Bài 3 – bước 3):
     *   sql = "DELETE FROM student WHERE student_id = ?"
     *   ps.setInt(1, id); return ps.executeUpdate() > 0;
     *   Hỏi SV: quên WHERE thì sao?  (xóa SẠCH bảng, executeUpdate trả về số dòng của cả bảng)
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM student WHERE student_id = ?";
        try (Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Lỗi xóa sinh viên: " + e.getMessage());
            return false;
        }
    }

    /**
     * Bài 5 – AI sinh code, ta phân tích rồi tối ưu: tìm sinh viên có GPA > minGpa, sắp xếp GPA giảm dần.
     *
     * Code AI thường đưa ra (KHÔNG chép nguyên – dùng để cùng SV tìm lỗi):
     *
     *   Statement st = DBConnect.getConnection().createStatement();
     *   ResultSet rs = st.executeQuery("SELECT * FROM student WHERE gpa > " + minGpa);
     *   while (rs.next()) {
     *       list.add(new Student(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4)));
     *   }
     *
     * TODO (DEMO Bài 5): sửa từng lỗi
     *   1. Nối chuỗi "gpa > " + minGpa   -> dấu ? + ps.setDouble(1, minGpa)   (chống SQL Injection)
     *   2. Không đóng conn / st / rs      -> try-with-resources
     *   3. SELECT *                       -> chỉ lấy cột cần + ORDER BY gpa DESC
     *   4. getDouble cho cột NULL         -> dùng lại mapRow (getObject(..., Double.class))
     *   5. Không bắt SQLException         -> catch, in lỗi, trả về list rỗng
     */
    public List<Student> findByGpaGreaterThan(double minGpa) {
        List<Student> list = new ArrayList<>();
        String sql = """
                SELECT student_id, student_name, gender, gpa
                FROM student
                WHERE gpa > ?
                ORDER BY gpa ESC
                """;
        try (Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, minGpa);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Lỗi tìm theo GPA: " + e.getMessage());
        }
        return list;
    }
}
