package connect;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;

/**
 * Bài 1 – Lớp chịu trách nhiệm tạo kết nối tới MySQL.
 * Các lớp Repository chỉ cần gọi DBConnect.getConnection().
 *
 * >>> SỬA USER / PASSWORD cho đúng với MySQL trên máy bạn <<<
 *     - MySQL Installer / MySQL Workbench: user root, mật khẩu đặt lúc cài
 *     - XAMPP (MariaDB): user root, mật khẩu RỖNG -> PASSWORD = ""
 */
public class DBConnect {

    //  jdbc:mysql://  localhost:3306  /lab06_jdbc  ?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Ho_Chi_Minh
    //  └ loại CSDL ┘  └ máy : cổng ┘  └ database ┘  └ bỏ SSL (môi trường học) ┘ └ cho phép đăng nhập MySQL 8 ┘ └ múi giờ ┘
    private static final String URL = "jdbc:mysql://localhost:3306/lab06_jdbc"
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Ho_Chi_Minh";
    private static final String USER = "root";
    private static final String PASSWORD = "Hahoangduy2608";

    /**
     * TODO (DEMO Bài 1):
     *   1. return DriverManager.getConnection(URL, USER, PASSWORD);   (import java.sql.DriverManager)
     *   2. Không cần Class.forName("com.mysql.cj.jdbc.Driver"): từ JDBC 4.0 driver tự nạp khi có file .jar trong classpath (thư mục lib/)
     *   Thử cố tình làm sai để thấy từng thông báo lỗi:
     *     - bỏ jar khỏi Build Path               -> No suitable driver found for jdbc:mysql://...
     *     - sai PASSWORD                         -> Access denied for user 'root'@'localhost' (using password: YES)
     *     - sai tên database                     -> Unknown database '...'
     *     - MySQL chưa chạy hoặc sai cổng        -> Communications link failure
     *     - bỏ allowPublicKeyRetrieval=true      -> Public Key Retrieval is not allowed   (MySQL 8)
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /** Chạy riêng file này để kiểm tra kết nối (Bài 1). */
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            System.out.println("Kết nối thành công tới: " + conn.getCatalog());
            System.out.println("MySQL: " + conn.getMetaData().getDatabaseProductVersion());
        } catch (SQLException e) {
            System.out.println("Kết nối thất bại: " + e.getMessage());
        }
    }
}
