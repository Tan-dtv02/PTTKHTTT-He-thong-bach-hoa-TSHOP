# TSHOP - Hệ thống bán hàng tạp hóa trực tuyến

Bài tập lớn môn Phân tích và thiết kế hệ thống thông tin (PTIT).

## Công nghệ sử dụng

| Thành phần       | Công nghệ                                 | Phiên bản        |
| ---------------- | ----------------------------------------- | ---------------- |
| Ngôn ngữ         | Java                                      | 17               |
| Framework        | Spring Boot (Spring MVC)                  | 3.5.7            |
| Truy cập dữ liệu | Spring Data JPA (Hibernate), JdbcTemplate | theo Spring Boot |
| Giao diện        | Thymeleaf, Bootstrap                      | 3.1 / 5.3.3      |
| Cơ sở dữ liệu    | MySQL                                     | 8.0              |
| Quản lý thư viện | Maven                                     | 3.9+             |
| IDE              | IntelliJ IDEA                             | -                |

## Cấu trúc thư mục

```
src/main/java/com/tshop
├── config/        # Cấu hình, kiểm tra đăng nhập
├── controller/    # Xử lý request
├── model/         # Entity ánh xạ bảng CSDL
├── repository/    # Truy vấn bằng Spring Data JPA
├── dao/           # Truy vấn thống kê bằng JdbcTemplate
└── dto/           # Dữ liệu form
src/main/resources
├── templates/     # Giao diện Thymeleaf
├── static/        # CSS
├── schema.sql     # Tạo 10 bảng
└── data.sql       # Dữ liệu mẫu
uploads/           # Ảnh sản phẩm
```

## Cách chạy

1. Cài JDK 17 trở lên và MySQL 8.
2. Copy `.env.example` thành `.env`, rồi điền mật khẩu MySQL của bạn.
3. Chạy `TshopApplication` trong IntelliJ, hoặc chạy lệnh `mvn spring-boot:run`.
4. Mở trình duyệt vào http://localhost:8080

Cơ sở dữ liệu `tshop` sẽ tự tạo và nạp dữ liệu mẫu mỗi lần chạy app.

## Tài khoản thử

- Khách hàng: an.nguyen@gmail.com / 123456
- Quản lý: admin / admin123

> Ảnh sản phẩm lấy trên Bách Hóa xanh, nên chỉ dùng cho mục đích học tập.
