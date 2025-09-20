# THIẾT KẾ GIAO DIỆN NGƯỜI DÙNG

## 1. WIREFRAME - KHUNG GIAO DIỆN

### 1.1. Màn hình đăng nhập
```
┌─────────────────────────────────────────────────────────┐
│                  HỆ THỐNG QUẢN LÝ BÁN HÀNG             │
├─────────────────────────────────────────────────────────┤
│                                                         │
│              ┌─────────────────────────────┐            │
│              │                             │            │
│              │        ĐĂNG NHẬP            │            │
│              │                             │            │
│              │  Username: [_______________] │            │
│              │                             │            │
│              │  Password: [_______________] │            │
│              │                             │            │
│              │  Role: [▼ Chọn vai trò    ] │            │
│              │                             │            │
│              │        [ĐĂNG NHẬP]          │            │
│              │                             │            │
│              │     Quên mật khẩu?          │            │
│              │                             │            │
│              └─────────────────────────────┘            │
│                                                         │
└─────────────────────────────────────────────────────────┘
```

### 1.2. Dashboard Admin
```
┌─────────────────────────────────────────────────────────┐
│ LOGO    │ Dashboard │ Sản phẩm │ Đơn hàng │ Báo cáo │ ☰ │
├─────────┴───────────┴──────────┴──────────┴─────────┴───┤
│ Xin chào Admin │                        │ Đăng xuất  │
├────────────────┴────────────────────────┴────────────────┤
│                                                         │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐       │
│  │Doanh thu hôm│ │Đơn hàng mới │ │Sản phẩm    │       │
│  │nay          │ │             │ │sắp hết     │       │
│  │45,000,000 ₫ │ │     12      │ │     5      │       │
│  └─────────────┘ └─────────────┘ └─────────────┘       │
│                                                         │
│  ┌───────────────────────────────────────────────────┐ │
│  │           BIỂU ĐỒ DOANH THU THEO THÁNG           │ │
│  │                                                   │ │
│  │    ▄                                              │ │
│  │   ▄█▄     ▄                                       │ │
│  │  ▄███▄   ▄█▄   ▄                                  │ │
│  │ ▄█████▄ ▄███▄ ▄█▄                                 │ │
│  │▄███████▄█████▄███▄                                │ │
│  │ T1  T2  T3  T4  T5  T6  T7  T8  T9  T10 T11 T12  │ │
│  └───────────────────────────────────────────────────┘ │
│                                                         │
│  ┌─────────────────┐ ┌─────────────────────────────────┐│
│  │ TOP SẢN PHẨM    │ │ HOẠT ĐỘNG GẦN ĐÂY                ││
│  │ BÁN CHẠY        │ │                                 ││
│  │                 │ │ • Đơn hàng #1234 đã thanh toán ││
│  │ 1. iPhone 15    │ │ • Sản phẩm ABC được thêm        ││
│  │ 2. MacBook Pro  │ │ • Khách hàng XYZ đăng ký        ││
│  │ 3. AirPods Pro  │ │ • Đơn hàng #1235 đang xử lý     ││
│  └─────────────────┘ └─────────────────────────────────┘│
└─────────────────────────────────────────────────────────┘
```

### 1.3. Màn hình quản lý sản phẩm
```
┌─────────────────────────────────────────────────────────┐
│ QUẢN LÝ SẢN PHẨM                                       │
├─────────────────────────────────────────────────────────┤
│ [+ Thêm sản phẩm] │ Tìm kiếm: [____________] [🔍]      │
├───────────────────┴─────────────────────────────────────┤
│                                                         │
│ ┌─────┬────────────────┬─────────┬────────┬────────────┐ │
│ │ Ảnh │ Tên sản phẩm   │ Giá     │ Tồn kho│ Thao tác   │ │
│ ├─────┼────────────────┼─────────┼────────┼────────────┤ │
│ │[📱] │ iPhone 15 Pro  │28,990,000│   45   │[✏️] [🗑️] │ │
│ │[💻] │ MacBook Pro M3 │52,990,000│   12   │[✏️] [🗑️] │ │
│ │[🎧] │ AirPods Pro 2  │ 6,490,000│   89   │[✏️] [🗑️] │ │
│ │[⌚] │ Apple Watch S9 │10,990,000│    5   │[✏️] [🗑️] │ │
│ └─────┴────────────────┴─────────┴────────┴────────────┘ │
│                                                         │
│              [◀ Trước] Trang 1/5 [Sau ▶]               │
└─────────────────────────────────────────────────────────┘
```

### 1.4. Form thêm/sửa sản phẩm
```
┌─────────────────────────────────────────────────────────┐
│ THÊM SẢN PHẨM MỚI                              [✖ Đóng] │
├─────────────────────────────────────────────────────────┤
│                                                         │
│ Tên sản phẩm: [_________________________________]      │
│                                                         │
│ Danh mục: [▼ Chọn danh mục                     ]       │
│                                                         │
│ Mô tả:                                                  │
│ ┌─────────────────────────────────────────────────────┐ │
│ │                                                     │ │
│ │                                                     │ │
│ │                                                     │ │
│ └─────────────────────────────────────────────────────┘ │
│                                                         │
│ Giá bán: [_______________] ₫  Giá nhập: [__________] ₫  │
│                                                         │
│ Số lượng: [_____] Tồn kho tối thiểu: [_____]           │
│                                                         │
│ Hình ảnh: [Chọn file...] [                          ]  │
│                                                         │
│                    [HỦY]  [LƯU SẢN PHẨM]               │
└─────────────────────────────────────────────────────────┘
```

### 1.5. Màn hình xử lý đơn hàng
```
┌─────────────────────────────────────────────────────────┐
│ TẠO ĐƠN HÀNG MỚI                                       │
├─────────────────────────────────────────────────────────┤
│                                                         │
│ ┌─────────────────────┐ ┌─────────────────────────────┐ │
│ │ THÔNG TIN KHÁCH HÀNG│ │ THÔNG TIN ĐƠN HÀNG          │ │
│ │                     │ │                             │ │
│ │ Tên: Nguyễn Văn A   │ │ Mã đơn: #DH001             │ │
│ │ SĐT: 0901234567     │ │ Ngày: 10/09/2025           │ │
│ │ Email: nva@gmai.com │ │ Nhân viên: Staff01          │ │
│ │ Địa chỉ: 123 ABC... │ │                             │ │
│ │                     │ │                             │ │
│ │ [Chọn KH khác]      │ │                             │ │
│ └─────────────────────┘ └─────────────────────────────┘ │
│                                                         │
│ ┌─────────────────────────────────────────────────────┐ │
│ │ DANH SÁCH SẢN PHẨM                                  │ │
│ │ ┌─────┬────────────┬────────┬──────┬──────────────┐ │ │
│ │ │ STT │ Sản phẩm   │ Đơn giá│ SL   │ Thành tiền   │ │ │
│ │ ├─────┼────────────┼────────┼──────┼──────────────┤ │ │
│ │ │  1  │iPhone 15   │28,990,000│  1 │ 28,990,000  │ │ │
│ │ │  2  │AirPods Pro │ 6,490,000│  2 │ 12,980,000  │ │ │
│ │ └─────┴────────────┴────────┴──────┴──────────────┘ │ │
│ │                                                     │ │
│ │ [+ Thêm sản phẩm]                                   │ │
│ └─────────────────────────────────────────────────────┘ │
│                                                         │
│ ┌─────────────────────────────────────────────────────┐ │
│ │ THANH TOÁN                                          │ │
│ │                                                     │ │
│ │ Tổng tiền hàng:                        41,970,000 ₫│ │
│ │ Giảm giá:                              -1,000,000 ₫│ │
│ │ Thuế VAT (10%):                         4,097,000 ₫│ │
│ │ ──────────────────────────────────────────────────  │ │
│ │ TỔNG CỘNG:                             45,067,000 ₫│ │
│ │                                                     │ │
│ │ Phương thức TT: [▼ Tiền mặt            ]           │ │
│ │                                                     │ │
│ │            [HỦY ĐƠN]  [THANH TOÁN]                 │ │
│ └─────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────┘
```

## 2. MOCKUP CHI TIẾT

### 2.1. Màn hình đăng nhập - Mockup màu
```
┌─────────────────────────────────────────────────────────┐
│                                                         │
│    🏪 SALES MANAGEMENT SYSTEM                          │
│                                                         │
│              ┌─────────────────────────────┐            │
│              │ 🔐      ĐĂNG NHẬP           │            │
│              │                             │            │
│              │  👤 Tên đăng nhập           │            │
│              │  ┌─────────────────────────┐ │            │
│              │  │                         │ │            │
│              │  └─────────────────────────┘ │            │
│              │                             │            │
│              │  🔒 Mật khẩu                │            │
│              │  ┌─────────────────────────┐ │            │
│              │  │ ••••••••••••••••••••••• │ │            │
│              │  └─────────────────────────┘ │            │
│              │                             │            │
│              │  👥 Vai trò                 │            │
│              │  ┌─────────────────────────┐ │            │
│              │  │ Nhân viên bán hàng   ▼ │ │            │
│              │  └─────────────────────────┘ │            │
│              │                             │            │
│              │     🟦 ĐĂNG NHẬP            │            │
│              │                             │            │
│              │     🔗 Quên mật khẩu?       │            │
│              │                             │            │
│              └─────────────────────────────┘            │
│                                                         │
│            💡 Demo: admin/admin123                      │
└─────────────────────────────────────────────────────────┘
```

### 2.2. Dashboard - Mockup với màu sắc
```
┌─────────────────────────────────────────────────────────┐
│🏪SalesSys │📊Dashboard│📦Sản phẩm│📋Đơn hàng│📈Báo cáo│⚙️│
├───────────┴──────────┴─────────┴────────┴───────┴──────┤
│👋 Xin chào, Admin                           👤Đăng xuất│
├────────────────────────────────────────────────────────┤
│                                                         │
│ 🟢 Hệ thống hoạt động bình thường                      │
│                                                         │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐       │
│  │💰 Doanh thu │ │📝 Đơn hàng  │ │⚠️ Cảnh báo  │       │
│  │   hôm nay   │ │   mới       │ │  hết hàng   │       │
│  │🟦45,000,000₫│ │    🟦12     │ │    🟨5      │       │
│  │  +12% ↗️    │ │   +3 ↗️     │ │             │       │
│  └─────────────┘ └─────────────┘ └─────────────┘       │
│                                                         │
│  ┌───────────────────────────────────────────────────┐ │
│  │         📊 BIỂU ĐỒ DOANH THU 7 NGÀY GẦN ĐÂY      │ │
│  │                                                   │ │
│  │ 50M│    📈                                        │ │
│  │ 40M│   ███   📈                                   │ │
│  │ 30M│  █████ ████  📈                              │ │
│  │ 20M│ ███████████ ████                             │ │
│  │ 10M│████████████████ 📈                           │ │
│  │  0 │────────────────────                         │ │
│  │    │T2 T3 T4 T5 T6 T7 CN                         │ │
│  └───────────────────────────────────────────────────┘ │
│                                                         │
│  ┌─────────────────┐ ┌─────────────────────────────────┐│
│  │🏆 TOP SẢN PHẨM  │ │📰 HOẠT ĐỘNG GẦN ĐÂY             ││
│  │                 │ │                                 ││
│  │1.📱iPhone 15 Pro│ │🟢 10:30 - Đơn #1234 thanh toán ││
│  │  Bán: 25 chiếc  │ │🟡 10:15 - Sản phẩm ABC thêm mới ││
│  │                 │ │🟢 09:45 - KH Nguyễn A đăng ký   ││
│  │2.💻MacBook Pro  │ │🟠 09:30 - Đơn #1235 đang xử lý  ││
│  │  Bán: 15 chiếc  │ │🔴 09:00 - iPhone hết hàng       ││
│  │                 │ │                                 ││
│  │3.🎧AirPods Pro  │ │           📄 Xem tất cả         ││
│  │  Bán: 45 chiếc  │ │                                 ││
│  └─────────────────┘ └─────────────────────────────────┘│
└─────────────────────────────────────────────────────────┘
```

## 3. DANH SÁCH THÀNH PHẦN GIAO DIỆN

### 3.1. Header Components
- **Logo**: Biểu tượng hệ thống
- **Navigation Menu**: Thanh menu chính
- **User Info**: Thông tin người dùng đang đăng nhập
- **Logout Button**: Nút đăng xuất

### 3.2. Form Components
- **Input Field**: Ô nhập liệu với validation
- **Select Dropdown**: Danh sách lựa chọn
- **Date Picker**: Chọn ngày tháng
- **File Upload**: Upload hình ảnh/file
- **Button**: Các nút thao tác (Lưu, Hủy, Xóa...)

### 3.3. Data Display Components
- **Data Table**: Bảng hiển thị danh sách
- **Card**: Thẻ hiển thị thông tin tóm tắt
- **Chart**: Biểu đồ (Line, Bar, Pie)
- **Statistics Widget**: Widget hiển thị số liệu

### 3.4. Modal/Popup Components
- **Confirmation Dialog**: Hộp thoại xác nhận
- **Alert/Notification**: Thông báo hệ thống
- **Loading Spinner**: Hiệu ứng loading

## 4. DANH SÁCH BIẾN CỐ (EVENTS)

### 4.1. Authentication Events
- `onLogin()`: Xử lý đăng nhập
- `onLogout()`: Xử lý đăng xuất
- `onSessionExpired()`: Hết phiên làm việc

### 4.2. Product Events
- `onAddProduct()`: Thêm sản phẩm mới
- `onEditProduct(id)`: Sửa sản phẩm
- `onDeleteProduct(id)`: Xóa sản phẩm
- `onSearchProduct(keyword)`: Tìm kiếm sản phẩm
- `onFilterByCategory(categoryId)`: Lọc theo danh mục

### 4.3. Order Events
- `onCreateOrder()`: Tạo đơn hàng mới
- `onAddOrderItem(productId)`: Thêm sản phẩm vào đơn
- `onRemoveOrderItem(itemId)`: Xóa sản phẩm khỏi đơn
- `onCalculateTotal()`: Tính tổng tiền
- `onProcessPayment()`: Xử lý thanh toán
- `onPrintInvoice()`: In hóa đơn

### 4.4. Customer Events
- `onRegisterCustomer()`: Đăng ký khách hàng
- `onUpdateCustomer(id)`: Cập nhật thông tin KH
- `onSearchCustomer(keyword)`: Tìm kiếm khách hàng

### 4.5. Report Events
- `onGenerateReport(type, dateRange)`: Tạo báo cáo
- `onExportReport(format)`: Xuất báo cáo
- `onFilterReport(criteria)`: Lọc dữ liệu báo cáo

## 5. RESPONSIVE DESIGN

### 5.1. Desktop (1920x1080)
- Layout 3 cột
- Menu ngang đầy đủ
- Bảng hiển thị nhiều cột

### 5.2. Tablet (768x1024)
- Layout 2 cột
- Menu có thể thu gọn
- Bảng scroll ngang

### 5.3. Mobile (375x667)
- Layout 1 cột
- Menu hamburger
- Bảng dạng card

## 6. COLOR SCHEME & TYPOGRAPHY

### 6.1. Màu sắc chính
- **Primary**: #007bff (Xanh dương)
- **Success**: #28a745 (Xanh lá)
- **Warning**: #ffc107 (Vàng)
- **Danger**: #dc3545 (Đỏ)
- **Secondary**: #6c757d (Xám)

### 6.2. Typography
- **Font chính**: "Segoe UI", sans-serif
- **Font tiêu đề**: 18px, font-weight: 600
- **Font nội dung**: 14px, font-weight: 400
- **Font nhỏ**: 12px, color: #6c757d
