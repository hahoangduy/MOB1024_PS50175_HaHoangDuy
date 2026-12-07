# MOB1024 – Lab 6: Kết nối CSDL với JDBC – bản **MySQL** (bản DEMO trên lớp)

> Dành cho sinh viên dùng **MySQL** (MySQL Workbench) hoặc **XAMPP** (MariaDB / phpMyAdmin) thay cho SQL Server.
> Nội dung, cấu trúc project và các `TODO` **giống hệt** bản SQL Server; chỉ khác driver, URL kết nối và script SQL.
>
> Đã có sẵn: driver `lib/mysql-connector-j-26.10.0.jar` (đã khai báo trong `.classpath`), script `sql/Lab6.sql` (cú pháp MySQL), URL / USER / PASSWORD trong `DBConnect`, `DBConnect.main()` để test kết nối, entity `Student` và `Tree`, `Main` (chỉ gọi repository và in kết quả).
> **Chưa có:** thân `getConnection()` và toàn bộ code JDBC trong `StudentRepository`, `TreeRepository`. Tìm các chỗ `TODO (DEMO Bài x)` để code.
> Project biên dịch và chạy được ngay: các method chưa code sẽ in "chưa cài đặt" và trả về giá trị rỗng.

## Bắt đầu
```bash
git clone https://github.com/huytv2222/MOB1024_Lab6_MySQL.git
```
- Clone vào thư mục **không dấu, không khoảng trắng** (vd `D:\Java2\MOB1024_Lab6_MySQL`).
- **Eclipse:** *File → Import → Existing Projects into Workspace* → chọn thư mục vừa clone.
- **IntelliJ:** *Open* thư mục → *Project Structure → Libraries → + → Java* → chọn `lib/mysql-connector-j-26.10.0.jar`; đánh dấu `src` là *Sources Root*.
- **VS Code** (Extension Pack for Java): mở thư mục, `lib/` được tự nhận trong *Referenced Libraries*.
- Cần JDK 17 trở lên. Cần **MySQL 8.0+** hoặc **MariaDB 10.4+** (XAMPP 7.4 trở lên).

## Cấu trúc project
```
MOB1024_Lab6_MySQL/
├── lib/mysql-connector-j-26.10.0.jar     driver MySQL (có sẵn)
├── sql/Lab6.sql                          tạo database lab06_jdbc, bảng student, tree + dữ liệu mẫu (MySQL)
└── src/
    ├── connect/DBConnect.java            TODO Bài 1: getConnection()
    ├── entity/Student.java, Tree.java     có sẵn – Bài 2: ánh xạ bảng → class
    ├── repository/StudentRepository.java TODO Bài 3: mapRow, getAll, getById, insert, update, delete
    │                                     TODO Bài 5: findByGpaGreaterThan (sửa code AI)
    ├── repository/TreeRepository.java    TODO Bài 4: làm y hệt cho bảng tree · Bài 5: countByLevel
    └── main/Main.java                    có sẵn – không có câu SQL nào
```

## Khác gì bản SQL Server?
| | SQL Server | MySQL |
|---|---|---|
| Driver (`lib/`) | `mssql-jdbc-12.6.3.jre11.jar` | `mysql-connector-j-26.10.0.jar` |
| URL | `jdbc:sqlserver://localhost:1433;databaseName=lab06_jdbc;…` | `jdbc:mysql://localhost:3306/lab06_jdbc?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Ho_Chi_Minh` |
| User mặc định | `sa` | `root` (XAMPP: mật khẩu rỗng) |
| Tên bảng trong SQL | `dbo.student` | `student` |
| Cột tự tăng | `INT IDENTITY(1,1)` | `INT AUTO_INCREMENT` |
| Chuỗi tiếng Việt | `NVARCHAR`, `N'...'` | `VARCHAR` + database `utf8mb4` |
| Số thực | `FLOAT` | `DOUBLE` (FLOAT của MySQL chỉ 4 byte, 3.2 đọc ra 3.200000047683716) |
| Công cụ | SSMS | MySQL Workbench / phpMyAdmin |

**Code Java không đổi:** `DriverManager`, `Connection`, `PreparedStatement`, `ResultSet`, `executeQuery`/`executeUpdate`, `RETURN_GENERATED_KEYS`… dùng y hệt. Đó chính là lợi ích của JDBC: đổi CSDL chỉ sửa driver + URL + câu SQL đặc thù.

> Bảng đối chiếu đầy đủ (kiểu dữ liệu, câu truy vấn, stored procedure, thông báo lỗi): xem [Phụ lục](#phụ-lục--bảng-đối-chiếu-đầy-đủ-sql-server--mysql) cuối file.

---

## Bài 1 – Tạo CSDL & kết nối (4đ)
1. Chạy `sql/Lab6.sql`:
   - **MySQL Workbench:** *File → Open SQL Script* → `sql/Lab6.sql` → bấm ⚡ (*Execute*, Ctrl+Shift+Enter).
   - **XAMPP:** bật **MySQL** trong XAMPP Control Panel → mở `http://localhost/phpmyadmin` → tab *SQL* (hoặc *Import*) → dán / chọn `sql/Lab6.sql` → *Go*.
2. Sửa `USER` / `PASSWORD` trong `DBConnect` cho đúng máy (XAMPP: `PASSWORD = ""`). Chạy `DBConnect.main()` **trước khi code** → `Kết nối thất bại: (Bài 1 – ... chưa cài đặt)`.
3. Code 1 dòng: `return DriverManager.getConnection(URL, USER, PASSWORD);` → chạy lại → `Kết nối thành công tới: lab06_jdbc`.
4. **Cố tình làm hỏng** để nhận mặt lỗi:

| Làm hỏng | Thông báo lỗi |
|---|---|
| Sai mật khẩu | `Access denied for user 'root'@'localhost' (using password: YES)` |
| Sai tên database | `Unknown database '...'` |
| Gỡ jar khỏi Build Path | `No suitable driver found for jdbc:mysql://...` |
| MySQL chưa chạy / sai cổng | `Communications link failure` |
| Bỏ `allowPublicKeyRetrieval=true` (MySQL 8) | `Public Key Retrieval is not allowed` |

> MySQL Workbench báo không kết nối được? Mở *Services* (Win + R → `services.msc`) → **MySQL80** → *Start*. XAMPP: bấm *Start* ở dòng MySQL; nếu cổng 3306 bị chiếm thì tắt MySQL80 trong *Services* trước.

## Bài 2 – Ánh xạ bảng → class (2đ)
| Cột | Thuộc tính | Lưu ý |
|---|---|---|
| `student_id INT AUTO_INCREMENT` | `int studentId` | DB tự sinh → constructor **không id** dùng khi thêm mới |
| `student_name VARCHAR(100) NOT NULL` | `String studentName` | |
| `gender VARCHAR(10) NULL` | `String gender` | String vốn chứa được null |
| `gpa DOUBLE NULL` | `Double gpa` | **wrapper** vì cột cho phép NULL |
| `parent_id INT NULL` (tree) | `Integer parentId` | NULL = node gốc |

## Bài 3 – StudentRepository + Main (2đ)
Khuôn chung cho mọi method (có ở đầu file `StudentRepository.java`):
```java
String sql = "... ? ...";                                  // ① dữ liệu người dùng nhập -> dấu ?
try (Connection conn = DBConnect.getConnection();          // ② mở kết nối
     PreparedStatement ps = conn.prepareStatement(sql)) {  // ③ chuẩn bị câu lệnh
    ps.setXxx(1, ...);                                     // ④ dấu ? đếm từ 1
    // ⑤ SELECT -> executeQuery() -> ResultSet | INSERT/UPDATE/DELETE -> executeUpdate() -> int
} catch (SQLException e) {                                 // ⑥ try-with-resources tự đóng rs -> ps -> conn
    System.out.println("Lỗi: " + e.getMessage());
}
```
1. Chạy `Main` **trước khi code** → toàn "chưa cài đặt", "(Không có dữ liệu)".
2. `mapRow()` → `getAll()`. Chạy → 5 sinh viên.
3. `insert()`: `RETURN_GENERATED_KEYS` lấy id mới; `setNull(3, Types.DOUBLE)` khi gpa null. Chạy → Main thử GPA = 5 → **CHECK** chặn:
   - MySQL: `Check constraint 'chk_student_gpa' is violated.`
   - MariaDB (XAMPP): `CONSTRAINT ... chk_student_gpa ... failed for ... student`
   - Lỗi được `catch`, chương trình vẫn chạy tiếp. (MySQL < 8.0.16 bỏ qua CHECK → thêm được GPA 5.)
4. `getById()`, `update()`, `delete()`. `delete(9999)` trả về `false` vì `executeUpdate()` = 0 chứ **không ném lỗi**.
5. Mở Workbench / phpMyAdmin `SELECT * FROM student;` sau mỗi lần chạy để thấy dữ liệu thật sự đổi.

> Câu hỏi: *Vì sao Main không có câu SQL nào?* · *Dấu `?` đếm từ 0 hay 1?* · *Quên `WHERE` trong DELETE thì sao?* (MySQL Workbench mặc định bật *Safe Updates* chặn DELETE không có WHERE theo khóa – nhưng JDBC thì **không** chặn) · *Không đóng Connection thì sao?*

## Bài 4 – TreeRepository (1đ)
1. Tự làm dựa vào StudentRepository (chỉ đổi tên bảng, tên cột).
2. Cột `parent_id` có NULL: đọc bằng `getObject("parent_id", Integer.class)`, ghi bằng `setObject(2, parentId, Types.INTEGER)`.
3. Code `getChildren()` → Main in cây đệ quy:
```
└─ University
    └─ Faculty of IT
        └─ Computer Science
            └─ Class CS01
```

## Bài 5 – AI sinh SQL + JDBC rồi tối ưu (1đ)
1. Prompt: *"Viết câu SQL **MySQL** và code JDBC (PreparedStatement + ResultSet) ánh xạ sang class Student(studentId, studentName, gender, gpa) cho yêu cầu: tìm tất cả sinh viên có GPA > 3.0"* (và *"đếm số node theo level"* cho bảng tree).
2. So code AI với mẫu "code AI thường đưa ra" trong comment của `findByGpaGreaterThan`, tìm lỗi: nối chuỗi (SQL Injection), không đóng tài nguyên, `SELECT *`, `getDouble` với cột NULL, không bắt `SQLException`.
3. Sửa và code `findByGpaGreaterThan()`, `countByLevel()`. Chạy Main kiểm tra.

---

## Phụ lục – Bảng đối chiếu đầy đủ SQL Server ↔ MySQL
Dùng khi chuyển code / câu SQL từ slide, Lab 7, Assignment (viết cho SQL Server) sang MySQL.

### 1. Kết nối (JDBC)
| | SQL Server | MySQL |
|---|---|---|
| File driver | `mssql-jdbc-12.6.3.jre11.jar` | `mysql-connector-j-26.10.0.jar` |
| Class driver (không cần `Class.forName`) | `com.microsoft.sqlserver.jdbc.SQLServerDriver` | `com.mysql.cj.jdbc.Driver` |
| URL | `jdbc:sqlserver://localhost:1433;databaseName=lab06_jdbc;encrypt=true;trustServerCertificate=true;` | `jdbc:mysql://localhost:3306/lab06_jdbc?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Ho_Chi_Minh` |
| Cổng mặc định | 1433 | 3306 |
| User mặc định | `sa` | `root` (XAMPP: mật khẩu rỗng) |
| Công cụ quản lý | SSMS | MySQL Workbench, phpMyAdmin |
| Dịch vụ Windows | `MSSQLSERVER` / `SQLEXPRESS` | `MySQL80` (XAMPP: bấm Start trong Control Panel) |

### 2. Tạo database và bảng (DDL)
| | SQL Server | MySQL |
|---|---|---|
| Xóa DB nếu có | `IF DB_ID('x') IS NOT NULL DROP DATABASE x;` (2016+: `DROP DATABASE IF EXISTS x`) | `DROP DATABASE IF EXISTS x;` |
| Tạo DB hỗ trợ tiếng Việt | `CREATE DATABASE x;` (dùng `NVARCHAR`) | `CREATE DATABASE x CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;` |
| Ngăn cách lô lệnh | `GO` | `;` |
| Schema | `dbo.student` | Không có, viết `student` (DB chính là schema) |
| Khóa tự tăng | `INT IDENTITY(1,1) PRIMARY KEY` | `INT AUTO_INCREMENT PRIMARY KEY` |
| Chuỗi Unicode | `NVARCHAR(100)`, giá trị `N'Nguyễn'` | `VARCHAR(100)` (DB `utf8mb4`), giá trị `'Nguyễn'` |
| Chuỗi dài | `NVARCHAR(MAX)` | `TEXT` / `LONGTEXT` |
| Số thực | `FLOAT` (8 byte) | **`DOUBLE`** (`FLOAT` của MySQL chỉ 4 byte, gây sai số) |
| Tiền | `DECIMAL(18,2)` hoặc `MONEY` | `DECIMAL(18,2)` |
| Đúng/sai | `BIT` | `BOOLEAN` (thực chất `TINYINT(1)`) |
| Ngày giờ | `DATE`, `DATETIME2` | `DATE`, `DATETIME` |
| CHECK | Luôn kiểm tra | Chỉ từ MySQL 8.0.16 / MariaDB 10.2; bản cũ hơn bỏ qua |
| Giá trị mặc định là thời điểm hiện tại | `DEFAULT GETDATE()` | `DEFAULT CURRENT_TIMESTAMP` |
| Đặt tên cột trùng từ khóa | `[level]` | `` `level` `` |
| Comment | `-- abc` | `-- abc` (**bắt buộc có dấu cách** sau `--`) hoặc `# abc` |

### 3. Câu truy vấn hay gặp
| Việc | SQL Server | MySQL |
|---|---|---|
| Lấy N dòng đầu | `SELECT TOP 5 * FROM student` | `SELECT * FROM student LIMIT 5` |
| Phân trang (bỏ 10, lấy 5) | `ORDER BY id OFFSET 10 ROWS FETCH NEXT 5 ROWS ONLY` | `ORDER BY id LIMIT 5 OFFSET 10` |
| Nối chuỗi | `a + ' ' + b` hoặc `CONCAT(a, ' ', b)` | `CONCAT(a, ' ', b)` (`+` sẽ cộng số) |
| Thay NULL | `ISNULL(gpa, 0)` | `IFNULL(gpa, 0)` (cả hai đều có `COALESCE`) |
| Độ dài chuỗi | `LEN(s)` | `CHAR_LENGTH(s)` (`LENGTH` đếm byte) |
| Thời điểm hiện tại | `GETDATE()` | `NOW()` |
| Lấy ngày hiện tại | `CAST(GETDATE() AS DATE)` | `CURDATE()` |
| Cộng ngày | `DATEADD(DAY, 7, d)` | `DATE_ADD(d, INTERVAL 7 DAY)` |
| Định dạng ngày | `FORMAT(d, 'dd/MM/yyyy')` | `DATE_FORMAT(d, '%d/%m/%Y')` |
| If trong câu SELECT | `IIF(gpa >= 3.2, 'Giỏi', 'Khá')` | `IF(gpa >= 3.2, 'Giỏi', 'Khá')` (`CASE WHEN` dùng được cả hai) |
| Id vừa thêm (trong SQL) | `SCOPE_IDENTITY()` | `LAST_INSERT_ID()` |
| Thêm, nếu trùng thì sửa | `MERGE ...` | `INSERT ... ON DUPLICATE KEY UPDATE ...` |
| Tìm kiếm `LIKE` | Không phân biệt hoa thường (theo collation mặc định) | Không phân biệt hoa thường (`utf8mb4_unicode_ci`) |
| Tên bảng hoa/thường | Không phân biệt | Windows không phân biệt, **Linux phân biệt** |

### 4. Stored procedure (Lab 7 mở rộng)
| | SQL Server | MySQL |
|---|---|---|
| Khai báo | `CREATE PROCEDURE sp_x @min FLOAT, @total INT OUTPUT AS BEGIN ... END` | `DELIMITER //` `CREATE PROCEDURE sp_x(IN p_min DOUBLE, OUT p_total INT) BEGIN ... END //` `DELIMITER ;` |
| Tham số | `@min` | `p_min` (không có `@`), ghi rõ `IN` / `OUT` / `INOUT` |
| Biến | `DECLARE @x INT; SET @x = 1;` | Trong procedure: `DECLARE x INT; SET x = 1;`. Ngoài procedure: `SET @x = 1;` |
| Gọi thử trong công cụ | `DECLARE @t INT; EXEC sp_x 1000, @t OUTPUT; SELECT @t;` | `CALL sp_x(1000, @t); SELECT @t;` |
| Xóa nếu có | `DROP PROCEDURE IF EXISTS sp_x` (2016+) | `DROP PROCEDURE IF EXISTS sp_x;` |
| **Gọi từ JDBC** | `conn.prepareCall("{call sp_x(?, ?)}")` + `registerOutParameter(2, Types.INTEGER)` | **Giống hệt** |

### 5. Code JDBC: gần như không đổi
| | Ghi chú |
|---|---|
| `DriverManager`, `Connection`, `PreparedStatement`, `ResultSet`, `CallableStatement` | Giống hệt |
| `executeQuery()` / `executeUpdate()` / `addBatch()` / `executeBatch()` | Giống hệt |
| `RETURN_GENERATED_KEYS` + `getGeneratedKeys()` | Chạy được cả hai |
| `setAutoCommit(false)`, `commit()`, `rollback()` | Giống hệt. MySQL cần bảng `ENGINE=InnoDB`, là mặc định từ MySQL 5.5 |
| `Types` cho cột số thực | `Types.FLOAT` (SQL Server) → nên dùng `Types.DOUBLE` (MySQL) |
| Mức cô lập transaction mặc định | SQL Server `READ COMMITTED`, MySQL `REPEATABLE READ` |
| Phải sửa khi đổi CSDL | Driver, URL, user/password, và **câu SQL đặc thù** (`dbo.`, `TOP`, `ISNULL`…) |

### 6. Lỗi thường gặp (`e.getMessage()` / `e.getErrorCode()`)
| Tình huống | SQL Server | MySQL |
|---|---|---|
| Chưa có jar | `No suitable driver found` | `No suitable driver found for jdbc:mysql://...` |
| Sai mật khẩu | `Login failed for user 'sa'` (18456) | `Access denied for user 'root'@'localhost'` (1045) |
| Sai tên database | `Cannot open database "..."` (4060) | `Unknown database '...'` (1049) |
| Server chưa chạy / sai cổng | `The TCP/IP connection to the host ... has failed` | `Communications link failure` |
| MySQL 8 thiếu tham số | | `Public Key Retrieval is not allowed`: thêm `allowPublicKeyRetrieval=true` |
| Chưa tạo bảng | `Invalid object name 'dbo.student'` (208) | `Table 'lab06_jdbc.student' doesn't exist` (1146) |
| Sai tên cột | `Invalid column name 'x'` (207) | `Unknown column 'x' in 'field list'` (1054) |
| Vi phạm CHECK | `The INSERT statement conflicted with the CHECK constraint ...` (547) | `Check constraint 'chk_student_gpa' is violated.` (3819) |
| Trùng khóa chính / unique | `Violation of PRIMARY KEY constraint ...` (2627) | `Duplicate entry '1' for key 'PRIMARY'` (1062) |
| Gọi nhầm `executeQuery` cho INSERT | `The statement did not return a result set.` | `Statement.executeQuery() cannot issue statements that do not produce result sets.` |

---
<sub>Driver MySQL Connector/J © Oracle, giấy phép GPLv2 kèm Universal FOSS Exception – tải từ Maven Central (`com.mysql:mysql-connector-j:26.10.0`).</sub>
