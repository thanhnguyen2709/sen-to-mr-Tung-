# SƠ ĐỒ CHỨC NĂNG (BFD) - MỨC 1 & 2

## 1. SƠ ĐỒ CHỨC NĂNG MỨC 1

```
┌─────────────────────────────────────────────────────────┐
│                HỆ THỐNG QUẢN LÝ BÁN HÀNG                │
│                                                         │
│  Input:                           Output:               │
│  - Thông tin sản phẩm            - Báo cáo doanh thu    │
│  - Đơn đặt hàng                  - Hóa đơn bán hàng     │
│  - Thông tin khách hàng          - Thông tin tồn kho    │
│  - Yêu cầu báo cáo               - Danh sách sản phẩm   │
│                                                         │
│  Tác nhân:                                             │
│  - Quản trị viên                                       │
│  - Nhân viên bán hàng                                  │
│  - Khách hàng                                          │
└─────────────────────────────────────────────────────────┘
```

## 2. SƠ ĐỒ CHỨC NĂNG MỨC 2

```
                           Quản trị viên
                                │
                    ┌───────────┼───────────┐
                    │           │           │
                    ▼           ▼           ▼
    ┌─────────────────────┬─────────────────────┬─────────────────────┐
    │   1. QUẢN LÝ        │   2. QUẢN LÝ        │   3. BÁO CÁO &      │
    │   SẢN PHẨM          │   ĐỚN HÀNG          │   THỐNG KÊ          │
    │                     │                     │                     │
    │ Input:              │ Input:              │ Input:              │
    │ - Thông tin SP      │ - Đơn đặt hàng      │ - Yêu cầu báo cáo   │
    │ - Giá bán           │ - Thông tin KH      │ - Khoảng thời gian  │
    │                     │                     │                     │
    │ Process:            │ Process:            │ Process:            │
    │ - Thêm/sửa/xóa SP   │ - Tạo đơn hàng      │ - Tính doanh thu    │
    │ - Cập nhật giá      │ - Xử lý thanh toán  │ - Thống kê SP       │
    │ - Quản lý tồn kho   │ - Cập nhật trạng thái│ - Phân tích KH      │
    │                     │                     │                     │
    │ Output:             │ Output:             │ Output:             │
    │ - Danh sách SP      │ - Hóa đơn           │ - Báo cáo doanh thu │
    │ - Thông tin tồn kho │ - Xác nhận đơn hàng │ - Thống kê bán hàng │
    └─────────────────────┴─────────────────────┴─────────────────────┘
                    │           │           │
                    └───────────┼───────────┘
                                │
                          Nhân viên bán hàng
                                │
    ┌─────────────────────┬─────────────────────┬─────────────────────┐
    │   4. QUẢN LÝ        │   5. QUẢN LÝ        │   6. XỬ LÝ          │
    │   KHÁCH HÀNG        │   KHO HÀNG          │   THANH TOÁN        │
    │                     │                     │                     │
    │ Input:              │ Input:              │ Input:              │
    │ - Thông tin KH      │ - Phiếu nhập hàng   │ - Thông tin TT      │
    │ - Lịch sử mua hàng  │ - Yêu cầu kiểm kê   │ - Số tiền           │
    │                     │                     │                     │
    │ Process:            │ Process:            │ Process:            │
    │ - Đăng ký KH mới    │ - Nhập hàng         │ - Tính tổng tiền    │
    │ - Cập nhật thông tin│ - Kiểm kê tồn kho   │ - Xử lý giảm giá    │
    │ - Phân loại KH      │ - Cảnh báo hết hàng │ - Tạo hóa đơn       │
    │                     │                     │                     │
    │ Output:             │ Output:             │ Output:             │
    │ - Profile KH        │ - Báo cáo tồn kho   │ - Hóa đơn thanh toán│
    │ - Danh sách KH VIP  │ - Cảnh báo stock    │ - Biên lai          │
    └─────────────────────┴─────────────────────┴─────────────────────┘
                                │
                                ▼
                           Khách hàng
```

## 3. MÔ TẢ CHI TIẾT CÁC MODULE

### 3.1. Module 1: Quản lý sản phẩm
**Chức năng**: Quản lý toàn bộ thông tin sản phẩm
- **Input**: Tên SP, mô tả, giá, danh mục, hình ảnh
- **Process**: CRUD sản phẩm, phân loại, cập nhật giá
- **Output**: Danh sách sản phẩm, thông tin chi tiết SP

### 3.2. Module 2: Quản lý đơn hàng  
**Chức năng**: Xử lý quy trình bán hàng
- **Input**: Thông tin KH, danh sách SP mua
- **Process**: Tạo đơn hàng, tính tổng tiền, cập nhật trạng thái
- **Output**: Hóa đơn, xác nhận đơn hàng

### 3.3. Module 3: Báo cáo & Thống kê
**Chức năng**: Tạo các báo cáo quản lý
- **Input**: Khoảng thời gian, loại báo cáo
- **Process**: Truy vấn dữ liệu, tính toán, phân tích
- **Output**: Báo cáo doanh thu, thống kê bán hàng

### 3.4. Module 4: Quản lý khách hàng
**Chức năng**: Quản lý thông tin và phân loại KH
- **Input**: Thông tin cá nhân, lịch sử mua hàng
- **Process**: Đăng ký, cập nhật, phân loại KH
- **Output**: Profile KH, danh sách KH VIP

### 3.5. Module 5: Quản lý kho hàng
**Chức năng**: Quản lý tồn kho và nhập hàng
- **Input**: Phiếu nhập, yêu cầu kiểm kê
- **Process**: Cập nhật tồn kho, cảnh báo
- **Output**: Báo cáo tồn kho, cảnh báo hết hàng

### 3.6. Module 6: Xử lý thanh toán
**Chức năng**: Xử lý thanh toán và xuất hóa đơn
- **Input**: Thông tin đơn hàng, phương thức TT
- **Process**: Tính toán, áp dụng khuyến mại
- **Output**: Hóa đơn, biên lai thanh toán
