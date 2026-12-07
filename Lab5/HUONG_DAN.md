# Lab 5 – Input & Output Streams (bản DEMO trên lớp)

Lý thuyết: [Giải thích Slide/Bai5-IO-Streams.md](../../Giải%20thích%20Slide/Bai5-IO-Streams.md)

> Đây là **khung project** để giảng viên code trực tiếp cùng sinh viên.
> Đã có sẵn: model `Student`, các `Main`, menu Bài 3, phần quản lý danh sách trong service, `TestFiles` (tạo file thử).
> **Chưa có:** toàn bộ phần đọc / ghi file và `implements Serializable` – tìm các chỗ `TODO (DEMO Bài x)` để code.
> Project biên dịch và chạy được ngay (các hàm đọc/ghi in "chưa cài đặt").
> Lời giải đầy đủ nằm ở project `Lab5`.

## Cấu trúc project
```
Lab5-Demo/src/lab5/
├── model/  Student.java   (TODO: implements Serializable – dùng chung)
├── bai1/  Main.java + io/NameFile.java             (TODO: write, read – BufferedWriter / BufferedReader, file .txt)
├── bai2/  Main.java + io/StudentFileStore.java     (TODO: writeToFile, readFromFile – Object Stream, file .dat)
├── bai3/  Main.java + service/StudentService.java  (menu có sẵn – TODO: loadFromFile, saveToFile)
└── bai4/  Main.java
    └── io/  SafeFileReader.java (TODO: readBinary, readText), TestFiles.java (có sẵn)
```
Tổ chức giống code demo CineJava buổi 5: phần đọc / ghi file nằm trong package **io**, **service** quản lý danh sách và gọi io, **Main** chỉ gọi và in kết quả.
Các file dữ liệu được tạo trong thư mục `data/` khi chạy (đường dẫn tương đối tính từ thư mục project).

---

## Kịch bản demo gợi ý

### Bài 1 – Ghi/đọc file văn bản (2đ)
1. Code `NameFile.write()` bằng `BufferedWriter` + **try-with-resources**, chỉ định `StandardCharsets.UTF_8`.
2. Chạy → mở `data/names.txt` bằng Notepad kiểm tra tiếng Việt.
3. Code `NameFile.read()` bằng `BufferedReader`, `readLine()` trả về `null` khi hết file.
> Câu hỏi: *Bỏ UTF-8 thì sao?* · *Không đóng writer thì file có dữ liệu không?* (buffer chưa flush)

### Bài 2 – Lưu/đọc danh sách đối tượng (2đ)
1. Code `writeToFile()` bằng `ObjectOutputStream` **khi `Student` chưa `implements Serializable`** → chạy thấy `NotSerializableException`.
2. Thêm `implements Serializable` + `serialVersionUID` → chạy lại thành công.
3. Code `readFromFile()`: ép kiểu `(List<Student>)`, bắt `IOException` và `ClassNotFoundException`; lỗi → trả về danh sách rỗng.

### Bài 3 – Model – Service – Main (2đ)
1. Chạy **trước khi sửa**: thêm 2 sinh viên → thoát → chạy lại → dữ liệu mất.
2. Code `loadFromFile()` (file chưa có → danh sách rỗng) và `saveToFile()`, dùng lại `StudentFileStore` của Bài 2.
3. Chạy lần 1 thêm 2 SV → thoát; chạy lần 2 chọn "Xem" → dữ liệu vẫn còn.

### Bài 4 – Xử lý tình huống lỗi file (2đ)
1. `TestFiles.prepare()` đã tạo sẵn: file rỗng, file sai định dạng, file text lẫn dòng lỗi, file hợp lệ.
2. Code `readBinary()`: kiểm tra `exists()`, `length() == 0`, bắt `StreamCorruptedException`, `EOFException` **trước** `IOException`.
3. Code `readText()`: try-catch **trong vòng lặp** để bỏ qua dòng lỗi mà vẫn đọc các dòng đúng.
4. Chạy → chương trình đi đến cuối, không bị dừng đột ngột.

### Bài 5 – Nhờ AI chấm điểm & nhận xét (1đ)
Gửi code Bài 2–4 vừa viết kèm prompt:
> *"Bạn là giảng viên Java. Hãy chấm điểm (thang 10) và nhận xét code đọc/ghi file sau theo tiêu chí: đúng yêu cầu, xử lý exception, đóng tài nguyên, tổ chức code. Chỉ ra lỗi tiềm ẩn và đề xuất cải thiện."*

Cùng SV đối chiếu góp ý của AI: try-with-resources, UTF-8, `serialVersionUID`, không `catch` rỗng, tách Service khỏi Main.
