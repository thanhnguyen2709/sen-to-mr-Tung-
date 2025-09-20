# THIẾT KẾ LỚP ĐỐI TƯỢNG

## 1. SƠ ĐỒ LỚP (CLASS DIAGRAM)

```
┌─────────────────────────────────┐
│           User                  │
├─────────────────────────────────┤
│ - userId: int                   │
│ - username: String              │
│ - password: String              │
│ - fullName: String              │
│ - email: String                 │
│ - phone: String                 │
│ - role: UserRole               │
│ - status: UserStatus           │
│ - createdAt: LocalDateTime     │
├─────────────────────────────────┤
│ + login(username, password): boolean │
│ + logout(): void               │
│ + changePassword(newPass): boolean   │
│ + updateProfile(info): boolean │
│ + hasRole(role): boolean       │
└─────────────────────────────────┘
           △
           │
    ┌──────┴──────┐
    │             │
┌───▼───┐    ┌────▼────┐
│ Admin │    │  Staff  │
├───────┤    ├─────────┤
│       │    │         │
├───────┤    ├─────────┤
│       │    │         │
└───────┘    └─────────┘

┌─────────────────────────────────┐
│          Customer               │
├─────────────────────────────────┤
│ - customerId: int              │
│ - userId: int                  │
│ - address: String              │
│ - city: String                 │
│ - district: String             │
│ - customerType: CustomerType   │
│ - createdAt: LocalDateTime     │
├─────────────────────────────────┤
│ + register(userInfo): boolean  │
│ + updateAddress(address): void │
│ + getOrderHistory(): List<Order> │
│ + calculateDiscount(): double  │
└─────────────────────────────────┘

┌─────────────────────────────────┐
│          Category               │
├─────────────────────────────────┤
│ - categoryId: int              │
│ - name: String                 │
│ - description: String          │
│ - status: CategoryStatus       │
│ - createdAt: LocalDateTime     │
├─────────────────────────────────┤
│ + addCategory(info): boolean   │
│ + updateCategory(info): boolean │
│ + deleteCategory(): boolean    │
│ + getProducts(): List<Product> │
└─────────────────────────────────┘
           │
           │ 1:N
           │
           ▼
┌─────────────────────────────────┐
│          Product                │
├─────────────────────────────────┤
│ - productId: int               │
│ - categoryId: int              │
│ - name: String                 │
│ - description: String          │
│ - price: BigDecimal            │
│ - costPrice: BigDecimal        │
│ - stockQty: int                │
│ - minStock: int                │
│ - status: ProductStatus        │
│ - imageUrl: String             │
│ - createdAt: LocalDateTime     │
├─────────────────────────────────┤
│ + addProduct(info): boolean    │
│ + updateProduct(info): boolean │
│ + updatePrice(price): boolean  │
│ + updateStock(qty): boolean    │
│ + checkAvailability(qty): boolean │
│ + isLowStock(): boolean        │
│ + calculateProfit(): BigDecimal │
└─────────────────────────────────┘
           │
           │ N:M
           │
           ▼
┌─────────────────────────────────┐
│          Order                  │
├─────────────────────────────────┤
│ - orderId: int                 │
│ - customerId: int              │
│ - userId: int                  │
│ - orderDate: LocalDateTime     │
│ - totalAmount: BigDecimal      │
│ - discount: BigDecimal         │
│ - taxAmount: BigDecimal        │
│ - finalAmount: BigDecimal      │
│ - paymentMethod: PaymentMethod │
│ - paymentStatus: PaymentStatus │
│ - orderStatus: OrderStatus     │
│ - notes: String                │
│ - orderItems: List<OrderItem>  │
├─────────────────────────────────┤
│ + createOrder(customerInfo): boolean │
│ + addItem(product, qty): boolean │
│ + removeItem(productId): boolean │
│ + calculateTotal(): BigDecimal │
│ + applyDiscount(amount): void  │
│ + processPayment(): boolean    │
│ + updateStatus(status): boolean │
│ + cancelOrder(): boolean       │
│ + generateInvoice(): Invoice   │
└─────────────────────────────────┘
           │
           │ 1:N
           │
           ▼
┌─────────────────────────────────┐
│         OrderItem               │
├─────────────────────────────────┤
│ - orderItemId: int             │
│ - orderId: int                 │
│ - productId: int               │
│ - quantity: int                │
│ - unitPrice: BigDecimal        │
│ - totalPrice: BigDecimal       │
│ - createdAt: LocalDateTime     │
├─────────────────────────────────┤
│ + calculateItemTotal(): BigDecimal │
│ + updateQuantity(qty): boolean │
│ + getProduct(): Product        │
└─────────────────────────────────┘

┌─────────────────────────────────┐
│         Payment                 │
├─────────────────────────────────┤
│ - paymentId: int               │
│ - orderId: int                 │
│ - amount: BigDecimal           │
│ - paymentDate: LocalDateTime   │
│ - paymentMethod: PaymentMethod │
│ - status: PaymentStatus        │
│ - notes: String                │
├─────────────────────────────────┤
│ + processPayment(): boolean    │
│ + refundPayment(): boolean     │
│ + validateAmount(): boolean    │
└─────────────────────────────────┘

┌─────────────────────────────────┐
│        Inventory                │
├─────────────────────────────────┤
│ - inventoryId: int             │
│ - productId: int               │
│ - type: InventoryType          │
│ - quantity: int                │
│ - notes: String                │
│ - createdAt: LocalDateTime     │
│ - createdBy: int               │
├─────────────────────────────────┤
│ + importStock(qty, notes): boolean │
│ + exportStock(qty, notes): boolean │
│ + adjustStock(qty, reason): boolean │
│ + getStockHistory(): List<Inventory> │
└─────────────────────────────────┘
```

## 2. DANH SÁCH LỚP VÀ THUỘC TÍNH

### 2.1. Lớp User (Người dùng)
**Mục đích**: Quản lý thông tin và xác thực người dùng

**Thuộc tính**:
- `userId: int` - ID duy nhất của người dùng
- `username: String` - Tên đăng nhập (duy nhất)
- `password: String` - Mật khẩu đã mã hóa
- `fullName: String` - Họ và tên đầy đủ
- `email: String` - Địa chỉ email (duy nhất)
- `phone: String` - Số điện thoại liên hệ
- `role: UserRole` - Vai trò (ADMIN, STAFF, CUSTOMER)
- `status: UserStatus` - Trạng thái (ACTIVE, INACTIVE)
- `createdAt: LocalDateTime` - Thời gian tạo tài khoản

**Phương thức**:
- `login(username, password): boolean` - Đăng nhập hệ thống
- `logout(): void` - Đăng xuất khỏi hệ thống
- `changePassword(newPassword): boolean` - Thay đổi mật khẩu
- `updateProfile(userInfo): boolean` - Cập nhật thông tin cá nhân
- `hasRole(role): boolean` - Kiểm tra quyền của người dùng

### 2.2. Lớp Customer (Khách hàng)
**Mục đích**: Mở rộng thông tin người dùng cho khách hàng

**Thuộc tính**:
- `customerId: int` - ID khách hàng
- `userId: int` - Tham chiếu đến User
- `address: String` - Địa chỉ nhà
- `city: String` - Thành phố
- `district: String` - Quận/huyện
- `customerType: CustomerType` - Loại khách hàng (REGULAR, VIP)
- `createdAt: LocalDateTime` - Ngày đăng ký

**Phương thức**:
- `register(userInfo): boolean` - Đăng ký tài khoản mới
- `updateAddress(address): void` - Cập nhật địa chỉ
- `getOrderHistory(): List<Order>` - Lấy lịch sử đơn hàng
- `calculateDiscount(): double` - Tính chiết khấu theo loại KH

### 2.3. Lớp Category (Danh mục)
**Mục đích**: Phân loại sản phẩm theo danh mục

**Thuộc tính**:
- `categoryId: int` - ID danh mục
- `name: String` - Tên danh mục
- `description: String` - Mô tả danh mục
- `status: CategoryStatus` - Trạng thái (ACTIVE, INACTIVE)
- `createdAt: LocalDateTime` - Ngày tạo

**Phương thức**:
- `addCategory(categoryInfo): boolean` - Thêm danh mục mới
- `updateCategory(categoryInfo): boolean` - Cập nhật danh mục
- `deleteCategory(): boolean` - Xóa danh mục
- `getProducts(): List<Product>` - Lấy danh sách sản phẩm

### 2.4. Lớp Product (Sản phẩm)
**Mục đích**: Quản lý thông tin sản phẩm và kho

**Thuộc tính**:
- `productId: int` - ID sản phẩm
- `categoryId: int` - ID danh mục
- `name: String` - Tên sản phẩm
- `description: String` - Mô tả chi tiết
- `price: BigDecimal` - Giá bán
- `costPrice: BigDecimal` - Giá nhập
- `stockQty: int` - Số lượng tồn kho
- `minStock: int` - Mức tồn kho tối thiểu
- `status: ProductStatus` - Trạng thái (ACTIVE, INACTIVE)
- `imageUrl: String` - Đường dẫn hình ảnh
- `createdAt: LocalDateTime` - Ngày tạo

**Phương thức**:
- `addProduct(productInfo): boolean` - Thêm sản phẩm mới
- `updateProduct(productInfo): boolean` - Cập nhật thông tin
- `updatePrice(price): boolean` - Cập nhật giá
- `updateStock(quantity): boolean` - Cập nhật tồn kho
- `checkAvailability(quantity): boolean` - Kiểm tra tồn kho
- `isLowStock(): boolean` - Kiểm tra sắp hết hàng
- `calculateProfit(): BigDecimal` - Tính lợi nhuận

### 2.5. Lớp Order (Đơn hàng)
**Mục đích**: Quản lý đơn hàng và quy trình bán

**Thuộc tính**:
- `orderId: int` - ID đơn hàng
- `customerId: int` - ID khách hàng
- `userId: int` - ID nhân viên xử lý
- `orderDate: LocalDateTime` - Ngày đặt hàng
- `totalAmount: BigDecimal` - Tổng tiền hàng
- `discount: BigDecimal` - Số tiền giảm giá
- `taxAmount: BigDecimal` - Tiền thuế
- `finalAmount: BigDecimal` - Tổng tiền cuối cùng
- `paymentMethod: PaymentMethod` - Phương thức thanh toán
- `paymentStatus: PaymentStatus` - Trạng thái thanh toán
- `orderStatus: OrderStatus` - Trạng thái đơn hàng
- `notes: String` - Ghi chú
- `orderItems: List<OrderItem>` - Danh sách sản phẩm

**Phương thức**:
- `createOrder(customerInfo): boolean` - Tạo đơn hàng mới
- `addItem(product, quantity): boolean` - Thêm sản phẩm
- `removeItem(productId): boolean` - Xóa sản phẩm
- `calculateTotal(): BigDecimal` - Tính tổng tiền
- `applyDiscount(amount): void` - Áp dụng giảm giá
- `processPayment(): boolean` - Xử lý thanh toán
- `updateStatus(status): boolean` - Cập nhật trạng thái
- `cancelOrder(): boolean` - Hủy đơn hàng
- `generateInvoice(): Invoice` - Tạo hóa đơn

### 2.6. Lớp OrderItem (Chi tiết đơn hàng)
**Mục đích**: Lưu thông tin từng sản phẩm trong đơn hàng

**Thuộc tính**:
- `orderItemId: int` - ID chi tiết đơn hàng
- `orderId: int` - ID đơn hàng
- `productId: int` - ID sản phẩm
- `quantity: int` - Số lượng
- `unitPrice: BigDecimal` - Đơn giá
- `totalPrice: BigDecimal` - Thành tiền
- `createdAt: LocalDateTime` - Ngày tạo

**Phương thức**:
- `calculateItemTotal(): BigDecimal` - Tính thành tiền
- `updateQuantity(quantity): boolean` - Cập nhật số lượng
- `getProduct(): Product` - Lấy thông tin sản phẩm

## 3. ENUM CLASSES

### 3.1. UserRole
```java
public enum UserRole {
    ADMIN("admin"),
    STAFF("staff"), 
    CUSTOMER("customer");
}
```

### 3.2. UserStatus
```java
public enum UserStatus {
    ACTIVE("active"),
    INACTIVE("inactive");
}
```

### 3.3. CustomerType
```java
public enum CustomerType {
    REGULAR("regular"),
    VIP("vip");
}
```

### 3.4. OrderStatus
```java
public enum OrderStatus {
    PENDING("pending"),
    PROCESSING("processing"),
    SHIPPED("shipped"),
    DELIVERED("delivered"),
    CANCELLED("cancelled");
}
```

### 3.5. PaymentStatus
```java
public enum PaymentStatus {
    PENDING("pending"),
    PAID("paid"),
    FAILED("failed");
}
```

### 3.6. PaymentMethod
```java
public enum PaymentMethod {
    CASH("cash"),
    CARD("card"),
    TRANSFER("transfer");
}
```
