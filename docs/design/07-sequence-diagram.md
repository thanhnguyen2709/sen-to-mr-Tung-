# MÔ HÌNH SEQUENCE DIAGRAM

## 1. SEQUENCE DIAGRAM - ĐĂNG NHẬP HỆ THỐNG

```
User              LoginController    UserService       Database
 │                       │              │               │
 │──login(username,pwd)──►│              │               │
 │                       │              │               │
 │                       │─validateInput►│               │
 │                       │◄─validation──│               │
 │                       │              │               │
 │                       │─authenticate─►│               │
 │                       │              │─findByUsername►│
 │                       │              │◄─user data────│
 │                       │              │               │
 │                       │              │─verifyPassword►│
 │                       │              │◄─result───────│
 │                       │◄─auth result─│               │
 │                       │              │               │
 │                       │─createSession►│               │
 │                       │◄─sessionId───│               │
 │                       │              │               │
 │◄─redirect to dashboard─│              │               │
```

### Mô tả luồng:
1. User nhập thông tin đăng nhập
2. LoginController validate input
3. UserService xác thực với database
4. Tạo session và chuyển hướng

---

## 2. SEQUENCE DIAGRAM - XỬ LÝ ĐƠN HÀNG

```
Staff        OrderController   OrderService   ProductService   Database    Customer
 │                 │               │              │             │           │
 │─createOrder────►│               │              │             │           │
 │                 │               │              │             │           │
 │                 │─validateCustomer─────────────►│             │           │
 │                 │               │              │─getCustomer►│           │
 │                 │               │              │◄─customer───│           │
 │                 │◄─customer info──────────────│             │           │
 │                 │               │              │             │           │
 │─addProduct─────►│               │              │             │           │
 │                 │─addOrderItem──►│              │             │           │
 │                 │               │─checkStock──►│             │           │
 │                 │               │              │─getProduct──►│           │
 │                 │               │              │◄─product────│           │
 │                 │               │◄─stock info──│             │           │
 │                 │               │              │             │           │
 │                 │               │─calculateTotal─────────────►│           │
 │                 │               │◄─total amount──────────────│           │
 │                 │◄─order total──│              │             │           │
 │                 │               │              │             │           │
 │─processPayment─►│               │              │             │           │
 │                 │─processPayment►│              │             │           │
 │                 │               │─updateStock──►│             │           │
 │                 │               │              │─updateProduct►│           │
 │                 │               │              │◄─result─────│           │
 │                 │               │─saveOrder────────────────────►│           │
 │                 │               │◄─order saved──────────────────│           │
 │                 │               │─sendConfirmation─────────────────────────►│
 │                 │◄─success──────│              │             │           │
 │◄─order created──│               │              │             │           │
```

### Mô tả luồng:
1. Staff tạo đơn hàng mới
2. Validate thông tin khách hàng
3. Thêm sản phẩm và kiểm tra tồn kho
4. Tính tổng tiền đơn hàng
5. Xử lý thanh toán
6. Cập nhật tồn kho và lưu đơn hàng
7. Gửi xác nhận cho khách hàng

---

## 3. SEQUENCE DIAGRAM - KHÁCH HÀNG ĐẶT HÀNG ONLINE

```
Customer    WebController   CartService   OrderService   ProductService   PaymentService   Database
   │              │             │            │              │                │             │
   │─addToCart───►│             │            │              │                │             │
   │              │─addItem────►│            │              │                │             │
   │              │             │─validateProduct──────────►│                │             │
   │              │             │            │              │─getProduct────►│             │
   │              │             │            │              │◄─product──────│             │
   │              │             │◄─validation result────────│                │             │
   │              │◄─cart updated──         │              │                │             │
   │◄─response────│             │            │              │                │             │
   │              │             │            │              │                │             │
   │─checkout────►│             │            │              │                │             │
   │              │─getCartItems►│           │              │                │             │
   │              │◄─cart items──│           │              │                │             │
   │              │             │            │              │                │             │
   │              │─createOrder─────────────►│              │                │             │
   │              │             │            │─validateStock─────────────────►│             │
   │              │             │            │              │─checkProducts──►│             │
   │              │             │            │              │◄─stock info────│             │
   │              │             │            │◄─validation result─────────────│             │
   │              │             │            │              │                │             │
   │              │             │            │─calculateTotal─────────────────►│             │
   │              │             │            │◄─total amount──────────────────│             │
   │              │             │            │              │                │             │
   │              │─processPayment──────────────────────────────────────────►│             │
   │              │             │            │              │                │─processPayment─►│
   │              │             │            │              │                │◄─payment result──│
   │              │◄─payment result─────────────────────────────────────────│             │
   │              │             │            │              │                │             │
   │              │             │            │─saveOrder──────────────────────────────────►│
   │              │             │            │◄─order saved───────────────────────────────│
   │              │             │            │              │                │             │
   │              │─clearCart───►│           │              │                │             │
   │              │◄─cart cleared│           │              │                │             │
   │◄─order success──           │            │              │                │             │
```

### Mô tả luồng:
1. Khách hàng thêm sản phẩm vào giỏ hàng
2. Validate sản phẩm và cập nhật giỏ hàng
3. Checkout - lấy danh sách sản phẩm trong giỏ
4. Tạo đơn hàng và validate tồn kho
5. Tính tổng tiền
6. Xử lý thanh toán online
7. Lưu đơn hàng và xóa giỏ hàng

---

## 4. SEQUENCE DIAGRAM - QUẢN LÝ SẢN PHẨM

```
Staff       ProductController   ProductService   CategoryService   FileService   Database
  │               │                 │                │              │           │
  │─addProduct───►│                 │                │              │           │
  │               │─validate input──►│                │              │           │
  │               │◄─validation─────│                │              │           │
  │               │                 │                │              │           │
  │               │─validateCategory────────────────►│              │           │
  │               │                 │                │─getCategory──►│           │
  │               │                 │                │◄─category────│           │
  │               │◄─category valid─────────────────│              │           │
  │               │                 │                │              │           │
  │─uploadImage───►│                 │                │              │           │
  │               │─uploadFile──────────────────────────────────────►│           │
  │               │◄─file url───────────────────────────────────────│           │
  │               │                 │                │              │           │
  │               │─saveProduct─────►│                │              │           │
  │               │                 │─createProduct─────────────────────────────►│
  │               │                 │◄─product saved────────────────────────────│
  │               │                 │                │              │           │
  │               │                 │─addToInventory─────────────────────────────►│
  │               │                 │◄─inventory updated─────────────────────────│
  │               │◄─success────────│                │              │           │
  │◄─product added──               │                │              │           │
```

### Mô tả luồng:
1. Staff nhập thông tin sản phẩm
2. Validate input và category
3. Upload hình ảnh sản phẩm
4. Lưu sản phẩm vào database
5. Cập nhật inventory với số lượng ban đầu

---

## 5. SEQUENCE DIAGRAM - XEM BÁO CÁO DOANH THU

```
Admin       ReportController   ReportService   OrderService   Database
  │               │               │              │            │
  │─viewSalesReport──────────────►│               │            │
  │               │─getDateRange──►│               │            │
  │               │◄─date range───│               │            │
  │               │               │               │            │
  │               │─generateReport►│               │            │
  │               │               │─getOrdersByDate───────────►│
  │               │               │               │─getSales──►│
  │               │               │               │◄─orders───│
  │               │               │◄─order data───────────────│
  │               │               │               │            │
  │               │               │─calculateRevenue──────────►│
  │               │               │◄─revenue data─────────────│
  │               │               │               │            │
  │               │               │─getTopProducts────────────►│
  │               │               │◄─product stats───────────│
  │               │               │               │            │
  │               │               │─getCustomerStats──────────►│
  │               │               │◄─customer data────────────│
  │               │◄─report data──│               │            │
  │               │               │               │            │
  │               │─formatReport──►│               │            │
  │               │◄─formatted────│               │            │
  │◄─sales report─│               │               │            │
```

### Mô tả luồng:
1. Admin yêu cầu xem báo cáo doanh thu
2. Lấy khoảng thời gian báo cáo
3. Truy vấn dữ liệu đơn hàng theo ngày
4. Tính toán doanh thu, sản phẩm bán chạy
5. Lấy thống kê khách hàng
6. Format và hiển thị báo cáo

---

## 6. INTERACTION OVERVIEW DIAGRAM - QUY TRÌNH BÁN HÀNG TỔNG QUAN

```
[Start] ──► [Login] ──► [Authentication] ──┐
                                           │
              ┌────────────────────────────┘
              │
              ▼
        [Main Menu] ──┬──► [Product Management] ──► [Add/Edit Product]
              │       │
              │       ├──► [Customer Management] ──► [Register Customer]
              │       │
              │       ├──► [Order Processing] ──┬──► [Create Order] ──► [Add Items]
              │       │                         │                        │
              │       │                         │                        ▼
              │       │                         │                   [Calculate Total]
              │       │                         │                        │
              │       │                         │                        ▼
              │       │                         │                   [Process Payment]
              │       │                         │                        │
              │       │                         │                        ▼
              │       │                         └──► [View Orders] ──► [Update Status]
              │       │
              │       └──► [Reports] ──┬──► [Sales Report]
              │                        │
              │                        ├──► [Inventory Report]
              │                        │
              │                        └──► [Customer Report]
              │
              ▼
          [Logout] ──► [End]
```

## 7. TIMING DIAGRAM - THỜI GIAN XỬ LÝ ĐỚN HÀNG

```
Time →    0s    1s    2s    3s    4s    5s    6s    7s    8s
         │     │     │     │     │     │     │     │     │
User     │■■■■■│     │     │     │     │     │     │     │  Input order
         │     │     │     │     │     │     │     │     │
UI       │     │■■■■■│     │     │     │     │     │■■■■■│  Validate & Display
         │     │     │     │     │     │     │     │     │
Service  │     │     │■■■■■│■■■■■│     │     │     │     │  Process order
         │     │     │     │     │     │     │     │     │
Database │     │     │     │■■■■■│■■■■■│     │     │     │  Save data
         │     │     │     │     │     │     │     │     │
Payment  │     │     │     │     │     │■■■■■│     │     │  Process payment
         │     │     │     │     │     │     │     │     │
Email    │     │     │     │     │     │     │     │■■■■■│  Send confirmation
```

### Phân tích thời gian:
- **0-1s**: User nhập thông tin đơn hàng
- **1-2s**: UI validate và hiển thị
- **2-4s**: Service xử lý logic business
- **3-5s**: Database lưu trữ dữ liệu
- **5-6s**: Payment gateway xử lý thanh toán
- **7-8s**: Gửi email xác nhận
- **Tổng thời gian**: ~8 giây cho một đơn hàng
