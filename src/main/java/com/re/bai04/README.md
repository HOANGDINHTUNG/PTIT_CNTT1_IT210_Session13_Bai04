# So sánh HQL và Native Query

### 1. Sự khác biệt cốt lõi
| Đặc điểm | HQL (Hibernate Query Language) | Native Query (SQL thuần) |
| :--- | :--- | :--- |
| **Đối tượng tác động** | Tác động lên các Entity (Java Class). | Tác động trực tiếp lên các Table/Column trong DB. |
| **Cú pháp** | Giống SQL nhưng sử dụng tên Class và tên thuộc tính của Java. | Sử dụng cú pháp riêng biệt của từng hệ quản trị (MySQL, Oracle...). |
| **Tính độc lập** | Độc lập với Database (Dialect sẽ tự chuyển đổi). | Phụ thuộc chặt chẽ vào Database đang dùng. |

### 2. Tại sao HQL an toàn hơn khi Database thay đổi?
- **Ánh xạ gián tiếp:** HQL truy vấn thông qua các Entity. Nếu bạn đổi tên cột trong Database (ví dụ: `exp_date` thành `expiry_date`), bạn chỉ cần cập nhật lại Annotation `@Column` trong Entity. Mã nguồn Java sử dụng HQL sẽ **không thay đổi**, vì nó vẫn gọi đến thuộc tính `expiryDate` của Class.
- **Tự động chuyển đổi Dialect:** Khi hệ thống chuyển từ MySQL sang PostgreSQL, HQL sẽ tự động điều chỉnh cú pháp tương ứng thông qua cấu hình Dialect, trong khi Native Query có thể bị lỗi do khác biệt về hàm hệ thống (ví dụ: hàm lấy ngày giờ hiện tại).
- **Tránh SQL Injection:** HQL khuyến khích sử dụng "Named Parameters" (`:paramName`), giúp tách biệt giữa câu lệnh và dữ liệu, ngăn chặn các cuộc tấn công chèn mã độc.