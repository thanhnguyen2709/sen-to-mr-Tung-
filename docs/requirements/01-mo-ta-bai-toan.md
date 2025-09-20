# MÔ TẢ BÀI TOÁN ĐỒ ÁN

## 1. Tổng quan về bài toán

### 1.1. Đặt vấn đề
Trong thời đại công nghệ 4.0, việc quản lý bán hàng truyền thống bằng sổ sách, giấy tờ gặp nhiều khó khăn:
- Khó theo dõi tồn kho, doanh thu
- Dễ xảy ra sai sót trong tính toán
- Mất thời gian tra cứu thông tin
- Khó phân tích xu hướng kinh doanh

### 1.2. Mục tiêu hệ thống
Xây dựng hệ thống quản lý bán hàng giúp:
- Tự động hóa quy trình bán hàng
- Quản lý hiệu quả sản phẩm, khách hàng
- Theo dõi doanh thu, lợi nhuận realtime
- Hỗ trợ ra quyết định kinh doanh

## 2. Phạm vi hệ thống

### 2.1. Chức năng chính
1. **Quản lý sản phẩm**
   - Thêm, sửa, xóa sản phẩm
   - Phân loại sản phẩm theo danh mục
   - Quản lý giá bán, giá nhập
   - Theo dõi tồn kho

2. **Quản lý khách hàng**
   - Lưu trữ thông tin khách hàng
   - Phân loại khách hàng (VIP, thường)
   - Theo dõi lịch sử mua hàng

3. **Xử lý đơn hàng**
   - Tạo đơn hàng mới
   - Cập nhật trạng thái đơn hàng
   - Xử lý thanh toán
   - In hóa đơn

4. **Quản lý kho**
   - Nhập hàng từ nhà cung cấp
   - Kiểm kê tồn kho
   - Cảnh báo hết hàng

5. **Người dùng và phân quyền**
   - Quản trị viên: Full quyền
   - Nhân viên bán hàng: Bán hàng, xem báo cáo
   - Khách hàng: Xem sản phẩm, đặt hàng

6. **Báo cáo thống kê**
   - Doanh thu theo ngày/tháng/năm
   - Sản phẩm bán chạy
   - Khách hàng VIP
   - Tồn kho sản phẩm

### 2.2. Giới hạn hệ thống
- Không quản lý nhà cung cấp
- Không tích hợp thanh toán online
- Không có module CRM nâng cao
- Chỉ hỗ trợ tiếng Việt

## 3. Tác nhân (Actor)

### 3.1. Quản trị viên (Admin)
- Quản lý toàn bộ hệ thống
- Tạo tài khoản nhân viên
- Xem tất cả báo cáo
- Backup/restore dữ liệu

### 3.2. Nhân viên bán hàng (Staff)
- Quản lý sản phẩm
- Xử lý đơn hàng
- Quản lý khách hàng
- Xem báo cáo bán hàng

### 3.3. Khách hàng (Customer)
- Xem danh sách sản phẩm
- Tìm kiếm sản phẩm
- Đặt hàng online
- Xem lịch sử mua hàng

## 4. Yêu cầu phi chức năng

### 4.1. Hiệu năng
- Thời gian phản hồi < 3 giây
- Hỗ trợ đồng thời 100 users
- Database có thể lưu 10,000+ sản phẩm

### 4.2. Bảo mật
- Mã hóa mật khẩu
- Phân quyền truy cập
- Log hoạt động người dùng

### 4.3. Giao diện
- Thân thiện, dễ sử dụng
- Responsive design
- Hỗ trợ nhiều trình duyệt

### 4.4. Tính sẵn sàng
- Hoạt động 24/7
- Backup tự động hàng ngày
- Khôi phục nhanh khi có sự cố
