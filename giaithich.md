
## PHẦN 1: PHÂN TÍCH LOGIC

### 1. Sự khác biệt giữa HTTP POST và HTTP PUT:
* **HTTP POST:** * **Mục đích:** Dùng để tạo mới một tài nguyên (Resource).
    * **Tính Idempotent (Tính đồng nhất):** **Không có tính Idempotent**. Nếu gửi cùng một request POST nhiều lần, hệ thống sẽ tạo ra nhiều tài nguyên trùng lặp khác nhau (sinh ra các ID mới).
* **HTTP PUT:**
    * **Mục đích:** Dùng để cập nhật (hoặc thay thế hoàn toàn) một tài nguyên đã biết trước ID.
    * **Tính Idempotent (Tính đồng nhất):** **Có tính Idempotent**. Dù bạn có gửi một request PUT trùng lặp bao nhiêu lần với cùng dữ liệu, trạng thái của tài nguyên đó trên hệ thống vẫn giữ nguyên không đổi.

### 2. Tại sao dùng POST cho cả hai hành động lại gây lỗi trùng lặp dữ liệu:
* **Lỗi logic khi không tìm thấy ID:** Trong đoạn mã cũ, nếu client truyền lên một `id` không tồn tại trong danh sách, hệ thống sẽ rơi vào nhánh `else` và thực hiện `customers.add(customer)`. Việc này vô tình tạo ra một bản ghi mới với ID không hợp lệ thay vì báo lỗi.
* **Lỗi khi bấm cập nhật quá nhanh (Race Condition):** Vì POST không có tính idempotent, khi người dùng nhấn nút cập nhật quá nhanh (nhiều click cùng lúc), request đầu tiên chưa xử lý xong để map ID cố định, các request gửi đến ngay sau đó sẽ bị hiểu nhầm là hành động tạo mới tài nguyên, dẫn đến sinh trùng dữ liệu.