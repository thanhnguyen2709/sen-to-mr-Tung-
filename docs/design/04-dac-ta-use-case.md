# ĐẶC TẢ USE CASE CHI TIẾT

## 1. UC001: ĐĂNG NHẬP HỆ THỐNG

| Thuộc tính | Giá trị |
|------------|---------|
| **Use Case ID** | UC001 |
| **Tên Use Case** | Đăng nhập hệ thống |
| **Actor chính** | Quản trị viên, Nhân viên, Khách hàng |
| **Mục tiêu** | Xác thực người dùng và cấp quyền truy cập hệ thống |
| **Tiền điều kiện** | - Người dùng có tài khoản hợp lệ<br>- Hệ thống đang hoạt động |
| **Hậu điều kiện** | - Người dùng được xác thực thành công<br>- Chuyển đến trang chủ tương ứng |

### Luồng sự kiện chính:
1. Người dùng truy cập trang đăng nhập
2. Nhập username và password
3. Nhấn nút "Đăng nhập"
4. Hệ thống kiểm tra thông tin đăng nhập
5. Nếu hợp lệ, hệ thống:
   - Tạo session cho người dùng
   - Chuyển đến trang chủ theo quyền
6. Hiển thị thông báo đăng nhập thành công

### Luồng thay thế:
**4a. Thông tin đăng nhập không hợp lệ:**
- 4a1. Hệ thống hiển thị thông báo lỗi
- 4a2. Quay lại bước 2

**4b. Tài khoản bị khóa:**
- 4b1. Hệ thống hiển thị thông báo tài khoản bị khóa
- 4b2. Kết thúc use case

---

## 2. UC005: XỬ LÝ ĐƠN HÀNG

| Thuộc tính | Giá trị |
|------------|---------|
| **Use Case ID** | UC005 |
| **Tên Use Case** | Xử lý đơn hàng |
| **Actor chính** | Nhân viên bán hàng |
| **Mục tiêu** | Tạo và xử lý đơn hàng từ khách hàng |
| **Tiền điều kiện** | - Nhân viên đã đăng nhập<br>- Có sản phẩm trong kho |
| **Hậu điều kiện** | - Đơn hàng được tạo thành công<br>- Tồn kho được cập nhật |

### Luồng sự kiện chính:
1. Nhân viên chọn "Tạo đơn hàng mới"
2. Tìm kiếm hoặc tạo mới thông tin khách hàng
3. Thêm sản phẩm vào đơn hàng:
   - Tìm sản phẩm
   - Nhập số lượng
   - Kiểm tra tồn kho
4. Hệ thống tính tổng tiền:
   - Tính tiền sản phẩm
   - Áp dụng giảm giá (nếu có)
   - Tính thuế VAT
5. Chọn phương thức thanh toán
6. Xác nhận đơn hàng
7. In hóa đơn
8. Cập nhật tồn kho

### Luồng thay thế:
**3a. Sản phẩm không đủ tồn kho:**
- 3a1. Hệ thống thông báo không đủ hàng
- 3a2. Đề xuất số lượng có sẵn
- 3a3. Nhân viên điều chỉnh số lượng hoặc chọn sản phẩm khác

**5a. Thanh toán không thành công:**
- 5a1. Hệ thống thông báo lỗi thanh toán
- 5a2. Đề xuất phương thức thanh toán khác
- 5a3. Quay lại bước 5

---

## 3. UC009: ĐẶT HÀNG (KHÁCH HÀNG)

| Thuộc tính | Giá trị |
|------------|---------|
| **Use Case ID** | UC009 |
| **Tên Use Case** | Đặt hàng |
| **Actor chính** | Khách hàng |
| **Mục tiêu** | Khách hàng đặt mua sản phẩm online |
| **Tiền điều kiện** | - Khách hàng đã đăng ký tài khoản<br>- Có sản phẩm trong giỏ hàng |
| **Hậu điều kiện** | - Đơn hàng được tạo với trạng thái "Chờ xử lý"<br>- Email xác nhận được gửi |

### Luồng sự kiện chính:
1. Khách hàng đăng nhập vào hệ thống
2. Xem giỏ hàng
3. Kiểm tra và điều chỉnh số lượng sản phẩm
4. Nhập thông tin giao hàng:
   - Địa chỉ giao hàng
   - Số điện thoại liên hệ
   - Ghi chú đặc biệt
5. Chọn phương thức vận chuyển
6. Chọn phương thức thanh toán
7. Xem lại thông tin đơn hàng
8. Xác nhận đặt hàng
9. Hệ thống tạo đơn hàng và gửi email xác nhận

### Luồng thay thế:
**2a. Giỏ hàng trống:**
- 2a1. Hệ thống thông báo giỏ hàng trống
- 2a2. Chuyển đến trang sản phẩm
- 2a3. Kết thúc use case

**8a. Khách hàng hủy đơn hàng:**
- 8a1. Quay lại giỏ hàng
- 8a2. Tiếp tục mua sắm hoặc kết thúc

---

## 4. UC004: QUẢN LÝ SẢN PHẨM

| Thuộc tính | Giá trị |
|------------|---------|
| **Use Case ID** | UC004 |
| **Tên Use Case** | Quản lý sản phẩm |
| **Actor chính** | Nhân viên bán hàng |
| **Mục tiêu** | Thêm, sửa, xóa sản phẩm trong hệ thống |
| **Tiền điều kiện** | - Nhân viên đã đăng nhập<br>- Có quyền quản lý sản phẩm |
| **Hậu điều kiện** | - Sản phẩm được cập nhật trong database<br>- Thông tin hiển thị trên website |

### Luồng sự kiện chính (Thêm sản phẩm):
1. Nhân viên chọn "Thêm sản phẩm mới"
2. Nhập thông tin sản phẩm:
   - Tên sản phẩm
   - Mô tả chi tiết
   - Giá bán, giá nhập
   - Danh mục
   - Thông số kỹ thuật
3. Upload hình ảnh sản phẩm
4. Nhập số lượng tồn kho ban đầu
5. Thiết lập trạng thái (còn hàng/hết hàng)
6. Xem trước thông tin sản phẩm
7. Lưu sản phẩm
8. Hệ thống xác nhận thêm thành công

### Luồng sự kiện chính (Sửa sản phẩm):
1. Tìm kiếm sản phẩm cần sửa
2. Chọn sản phẩm từ danh sách
3. Chỉnh sửa thông tin cần thiết
4. Cập nhật hình ảnh (nếu cần)
5. Lưu thay đổi
6. Hệ thống xác nhận cập nhật thành công

### Luồng thay thế:
**7a. Lỗi khi lưu sản phẩm:**
- 7a1. Hệ thống hiển thị thông báo lỗi
- 7a2. Kiểm tra lại thông tin nhập
- 7a3. Quay lại bước 6

**3a. File hình ảnh không hợp lệ:**
- 3a1. Hệ thống thông báo định dạng file không đúng
- 3a2. Chọn file hình ảnh khác
- 3a3. Tiếp tục với bước 4

---

## 5. BIỂU ĐỒ HOẠT ĐỘNG - ACTIVITY DIAGRAM

### 5.1. Activity Diagram - Xử lý đơn hàng

```
Start
  │
  ▼
┌─────────────────┐
│ Tạo đơn hàng    │
│     mới         │
└─────────┬───────┘
          │
          ▼
┌─────────────────┐
│ Chọn khách hàng │
└─────────┬───────┘
          │
          ▼
┌─────────────────┐    ┌─────────────────┐
│ Thêm sản phẩm   │───▶│ Kiểm tra tồn kho│
└─────────┬───────┘    └─────────┬───────┘
          │                      │
          ▼                      ▼
┌─────────────────┐    ┌─────────────────┐
│ Tính tổng tiền  │    │ Đủ hàng?        │
└─────────┬───────┘    └─────────┬───────┘
          │                      │ No
          ▼                      ▼
┌─────────────────┐    ┌─────────────────┐
│ Xử lý thanh toán│    │ Thông báo       │
└─────────┬───────┘    │ không đủ hàng   │
          │            └─────────────────┘
          ▼
┌─────────────────┐
│ In hóa đơn      │
└─────────┬───────┘
          │
          ▼
┌─────────────────┐
│ Cập nhật tồn kho│
└─────────┬───────┘
          │
          ▼
        End
```
