/* ======================================
   LAB 06 - FULL MySQL SCRIPT
   (bản MySQL của Lab6.sql – cùng database, bảng, dữ liệu mẫu với bản SQL Server)
   - Drop DB if exists
   - Create DB
   - Create tables: student, tree (independent)
   - Insert sample data

   Chạy được trên MySQL 8.0+ (MySQL Workbench) và MariaDB 10.4+ (XAMPP / phpMyAdmin).
   Khác bản SQL Server:
     IDENTITY(1,1)      -> AUTO_INCREMENT
     NVARCHAR, N'...'   -> VARCHAR + database utf8mb4 (lưu được tiếng Việt)
     FLOAT              -> DOUBLE  (FLOAT của MySQL chỉ 4 byte: 3.2 đọc ra 3.200000047683716)
     dbo.student        -> student (MySQL không có schema dbo)
     GO                 -> ;
   ====================================== */

-- 1) DROP DATABASE if exists
DROP DATABASE IF EXISTS lab06_jdbc;

-- 2) CREATE DATABASE (utf8mb4 để lưu tiếng Việt có dấu)
CREATE DATABASE lab06_jdbc CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE lab06_jdbc;

/* ======================================
   3) CREATE TABLE: student
   ====================================== */
CREATE TABLE student (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    gender VARCHAR(10),
    gpa DOUBLE,
    CONSTRAINT chk_student_gpa CHECK (gpa >= 0 AND gpa <= 4.0)
);

/* ======================================
   4) CREATE TABLE: tree (no foreign key)
   ====================================== */
CREATE TABLE tree (
    node_id INT AUTO_INCREMENT PRIMARY KEY,
    node_name VARCHAR(100) NOT NULL,
    parent_id INT NULL,
    level INT NOT NULL
);

/* ======================================
   5) INSERT SAMPLE DATA: student (5 rows)
   ====================================== */
INSERT INTO student (student_name, gender, gpa) VALUES
('Nguyễn Văn An', 'Nam', 3.2),
('Trần Thị Bình', 'Nữ', 3.6),
('Lê Hoàng Cường', 'Nam', 2.8),
('Phạm Ngọc Diệp', 'Nữ', 3.9),
('Vũ Minh Đức', 'Nam', 3.0);

/* ======================================
   6) INSERT SAMPLE DATA: tree (tree structure)
   ====================================== */
INSERT INTO tree (node_name, parent_id, level) VALUES
-- Level 1 (Root)
('University', NULL, 1),

-- Level 2
('Faculty of IT', 1, 2),
('Faculty of Business', 1, 2),

-- Level 3
('Computer Science', 2, 3),
('Software Engineering', 2, 3),
('Accounting', 3, 3),
('Marketing', 3, 3),

-- Level 4
('Class SE01', 5, 4),
('Class SE02', 5, 4),
('Class CS01', 4, 4);

/* ======================================
   7) CHECK DATA
   ====================================== */
SELECT * FROM student ORDER BY student_id;
SELECT * FROM tree ORDER BY level, parent_id, node_id;
