# MÔ HÌNH USE CASE

## 1. SƠ ĐỒ USE CASE TỔNG QUAN

```
                    ┌─────────────────┐
                    │  Quản trị viên  │
                    └─────────┬───────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        │                     │                     │
        ▼                     ▼                     ▼
┌──────────────┐    ┌──────────────┐    ┌──────────────┐
│ Quản lý      │    │ Quản lý      │    │ Xem báo cáo  │
│ người dùng   │    │ hệ thống     │    │ tổng hợp     │
└──────────────┘    └──────────────┘    └──────────────┘

                    ┌─────────────────┐
                    │ Nhân viên bán   │
                    │     hàng        │
                    └─────────┬───────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        │                     │                     │
        ▼                     ▼                     ▼
┌──────────────┐    ┌──────────────┐    ┌──────────────┐
│ Quản lý      │    │ Xử lý        │    │ Quản lý      │
│ sản phẩm     │    │ đơn hàng     │    │ khách hàng   │
└──────────────┘    └──────────────┘    └──────────────┘
        │                     │                     │
        └─────────────────────┼─────────────────────┘
                              │
                              ▼
                    ┌──────────────┐
                    │ Quản lý kho  │
                    │    hàng      │
                    └──────────────┘

                    ┌─────────────────┐
                    │   Khách hàng    │
                    └─────────┬───────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        │                     │                     │
        ▼                     ▼                     ▼
┌──────────────┐    ┌──────────────┐    ┌──────────────┐
│ Xem sản phẩm │    │ Đặt hàng     │    │ Theo dõi     │
│              │    │              │    │ đơn hàng     │
└──────────────┘    └──────────────┘    └──────────────┘
```

## 2. DANH SÁCH USE CASE CHI TIẾT

### 2.1. Use Case của Quản trị viên

#### UC001: Đăng nhập hệ thống
- **Actor**: Quản trị viên, Nhân viên, Khách hàng
- **Mô tả**: Đăng nhập vào hệ thống với tài khoản hợp lệ
- **Tiền điều kiện**: Có tài khoản trong hệ thống
- **Luồng chính**:
  1. Nhập username và password
  2. Hệ thống xác thực thông tin
  3. Chuyển đến trang chủ tương ứng với quyền

#### UC002: Quản lý người dùng
- **Actor**: Quản trị viên
- **Mô tả**: Tạo, sửa, xóa tài khoản người dùng
- **Tiền điều kiện**: Đã đăng nhập với quyền admin
- **Luồng chính**:
  1. Chọn chức năng quản lý người dùng
  2. Thêm/sửa/xóa thông tin người dùng
  3. Phân quyền cho người dùng
  4. Lưu thay đổi

#### UC003: Xem báo cáo tổng hợp
- **Actor**: Quản trị viên
- **Mô tả**: Xem các báo cáo doanh thu, thống kê toàn hệ thống
- **Tiền điều kiện**: Đã đăng nhập với quyền admin
- **Luồng chính**:
  1. Chọn loại báo cáo
  2. Chọn khoảng thời gian
  3. Hệ thống tạo báo cáo
  4. Hiển thị kết quả

### 2.2. Use Case của Nhân viên bán hàng

#### UC004: Quản lý sản phẩm
- **Actor**: Nhân viên bán hàng
- **Mô tả**: Thêm, sửa, xóa sản phẩm và cập nhật giá
- **Tiền điều kiện**: Đã đăng nhập với quyền nhân viên
- **Luồng chính**:
  1. Chọn chức năng quản lý sản phẩm
  2. Thêm sản phẩm mới hoặc chỉnh sửa sản phẩm có sẵn
  3. Nhập thông tin: tên, mô tả, giá, danh mục
  4. Upload hình ảnh sản phẩm
  5. Lưu thông tin

#### UC005: Xử lý đơn hàng
- **Actor**: Nhân viên bán hàng
- **Mô tả**: Tạo đơn hàng mới, xử lý thanh toán, cập nhật trạng thái
- **Tiền điều kiện**: Đã đăng nhập với quyền nhân viên
- **Luồng chính**:
  1. Tạo đơn hàng mới
  2. Chọn khách hàng (hoặc tạo mới)
  3. Thêm sản phẩm vào đơn hàng
  4. Tính tổng tiền (bao gồm thuế, giảm giá)
  5. Xử lý thanh toán
  6. In hóa đơn

#### UC006: Quản lý khách hàng
- **Actor**: Nhân viên bán hàng
- **Mô tả**: Đăng ký khách hàng mới, cập nhật thông tin, phân loại
- **Tiền điều kiện**: Đã đăng nhập với quyền nhân viên
- **Luồng chính**:
  1. Tìm kiếm khách hàng hoặc tạo mới
  2. Nhập/cập nhật thông tin cá nhân
  3. Xem lịch sử mua hàng
  4. Phân loại khách hàng (VIP, thường)
  5. Lưu thông tin

#### UC007: Quản lý kho hàng
- **Actor**: Nhân viên bán hàng
- **Mô tả**: Nhập hàng, kiểm kê tồn kho, cảnh báo hết hàng
- **Tiền điều kiện**: Đã đăng nhập với quyền nhân viên
- **Luồng chính**:
  1. Chọn chức năng quản lý kho
  2. Nhập hàng mới hoặc kiểm kê
  3. Cập nhật số lượng tồn kho
  4. Xem cảnh báo sản phẩm sắp hết
  5. Tạo báo cáo tồn kho

### 2.3. Use Case của Khách hàng

#### UC008: Xem sản phẩm
- **Actor**: Khách hàng
- **Mô tả**: Xem danh sách sản phẩm, tìm kiếm, xem chi tiết
- **Tiền điều kiện**: Không cần đăng nhập
- **Luồng chính**:
  1. Truy cập trang danh sách sản phẩm
  2. Lọc theo danh mục, giá
  3. Tìm kiếm sản phẩm
  4. Xem chi tiết sản phẩm
  5. So sánh sản phẩm

#### UC009: Đặt hàng
- **Actor**: Khách hàng
- **Mô tả**: Thêm sản phẩm vào giỏ hàng và đặt hàng
- **Tiền điều kiện**: Đã đăng nhập hoặc đăng ký
- **Luồng chính**:
  1. Thêm sản phẩm vào giỏ hàng
  2. Xem giỏ hàng, điều chỉnh số lượng
  3. Nhập thông tin giao hàng
  4. Chọn phương thức thanh toán
  5. Xác nhận đơn hàng

#### UC010: Theo dõi đơn hàng
- **Actor**: Khách hàng
- **Mô tả**: Xem trạng thái đơn hàng, lịch sử mua hàng
- **Tiền điều kiện**: Đã đăng nhập và có đơn hàng
- **Luồng chính**:
  1. Đăng nhập vào tài khoản
  2. Vào mục "Đơn hàng của tôi"
  3. Xem danh sách đơn hàng
  4. Xem chi tiết và trạng thái từng đơn
  5. Theo dõi vận chuyển

## 3. MỐI QUAN HỆ GIỮA CÁC USE CASE

### 3.1. Include
- UC005 (Xử lý đơn hàng) **include** UC001 (Đăng nhập hệ thống)
- UC004 (Quản lý sản phẩm) **include** UC001 (Đăng nhập hệ thống)
- UC009 (Đặt hàng) **include** UC008 (Xem sản phẩm)

### 3.2. Extend
- UC008 (Xem sản phẩm) **extend** UC009 (Đặt hàng)
- UC006 (Quản lý khách hàng) **extend** UC005 (Xử lý đơn hàng)

### 3.3. Generalization
- UC001 (Đăng nhập hệ thống) là use case chung cho tất cả actor
