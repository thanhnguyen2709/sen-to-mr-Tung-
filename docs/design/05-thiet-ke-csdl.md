# THIẾT KẾ CƠ SỞ DỮ LIỆU

## 1. SƠ ĐỒ ERD (Entity Relationship Diagram)

```
                    ┌──────────────┐
                    │    USERS     │
                    │──────────────│
                    │ user_id (PK) │
                    │ username     │
                    │ password     │
                    │ full_name    │
                    │ email        │
                    │ phone        │
                    │ role         │
                    │ status       │
                    │ created_at   │
                    └──────┬───────┘
                           │
                           │ 1:N
                           │
    ┌──────────────┐      ▼      ┌──────────────┐
    │  CATEGORIES  │              │  CUSTOMERS   │
    │──────────────│              │──────────────│
    │category_id(PK)│              │customer_id(PK)│
    │ name         │              │ user_id (FK) │
    │ description  │              │ address      │
    │ status       │              │ city         │
    │ created_at   │              │ district     │
    └──────┬───────┘              │ customer_type│
           │                      │ created_at   │
           │ 1:N                  └──────┬───────┘
           │                             │
           ▼                             │ 1:N
    ┌──────────────┐                     │
    │   PRODUCTS   │                     ▼
    │──────────────│              ┌──────────────┐
    │ product_id(PK)│              │    ORDERS    │
    │category_id(FK)│              │──────────────│
    │ name         │              │ order_id (PK)│
    │ description  │              │customer_id(FK)│
    │ price        │              │ user_id (FK) │
    │ cost_price   │              │ order_date   │
    │ stock_qty    │              │ total_amount │
    │ min_stock    │              │ discount     │
    │ status       │              │ tax_amount   │
    │ image_url    │              │ final_amount │
    │ created_at   │              │ payment_method│
    └──────┬───────┘              │ payment_status│
           │                      │ order_status │
           │ 1:N                  │ notes        │
           │                      │ created_at   │
           ▼                      └──────┬───────┘
    ┌──────────────┐                     │
    │ ORDER_ITEMS  │                     │ 1:N
    │──────────────│                     │
    │order_item_id(PK)│                  ▼
    │ order_id (FK)│              ┌──────────────┐
    │product_id(FK)│              │   PAYMENTS   │
    │ quantity     │              │──────────────│
    │ unit_price   │              │ payment_id(PK)│
    │ total_price  │              │ order_id (FK)│
    │ created_at   │              │ amount       │
    └──────────────┘              │ payment_date │
                                  │ payment_method│
                                  │ status       │
                                  │ notes        │
                                  └──────────────┘

           ┌──────────────┐
           │ INVENTORY    │
           │──────────────│
           │inventory_id(PK)│
           │product_id(FK)│
           │ type         │  
           │ quantity     │
           │ notes        │
           │ created_at   │
           │ created_by   │
           └──────────────┘
```

## 2. SƠ ĐỒ RDM (Relational Data Model)

### 2.1. Bảng USERS
| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| user_id | INT | PK, AUTO_INCREMENT | ID người dùng |
| username | VARCHAR(50) | UNIQUE, NOT NULL | Tên đăng nhập |
| password | VARCHAR(255) | NOT NULL | Mật khẩu (đã mã hóa) |
| full_name | VARCHAR(100) | NOT NULL | Họ và tên |
| email | VARCHAR(100) | UNIQUE | Email |
| phone | VARCHAR(15) | | Số điện thoại |
| role | ENUM('admin','staff','customer') | NOT NULL | Vai trò |
| status | ENUM('active','inactive') | DEFAULT 'active' | Trạng thái |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Ngày tạo |

### 2.2. Bảng CATEGORIES
| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| category_id | INT | PK, AUTO_INCREMENT | ID danh mục |
| name | VARCHAR(100) | NOT NULL | Tên danh mục |
| description | TEXT | | Mô tả |
| status | ENUM('active','inactive') | DEFAULT 'active' | Trạng thái |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Ngày tạo |

### 2.3. Bảng PRODUCTS
| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| product_id | INT | PK, AUTO_INCREMENT | ID sản phẩm |
| category_id | INT | FK → categories(category_id) | ID danh mục |
| name | VARCHAR(200) | NOT NULL | Tên sản phẩm |
| description | TEXT | | Mô tả sản phẩm |
| price | DECIMAL(10,2) | NOT NULL | Giá bán |
| cost_price | DECIMAL(10,2) | | Giá nhập |
| stock_qty | INT | DEFAULT 0 | Số lượng tồn kho |
| min_stock | INT | DEFAULT 0 | Mức tồn kho tối thiểu |
| status | ENUM('active','inactive') | DEFAULT 'active' | Trạng thái |
| image_url | VARCHAR(255) | | Đường dẫn hình ảnh |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Ngày tạo |

### 2.4. Bảng CUSTOMERS
| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| customer_id | INT | PK, AUTO_INCREMENT | ID khách hàng |
| user_id | INT | FK → users(user_id) | ID người dùng |
| address | VARCHAR(255) | | Địa chỉ |
| city | VARCHAR(50) | | Thành phố |
| district | VARCHAR(50) | | Quận/huyện |
| customer_type | ENUM('regular','vip') | DEFAULT 'regular' | Loại khách hàng |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Ngày tạo |

### 2.5. Bảng ORDERS
| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| order_id | INT | PK, AUTO_INCREMENT | ID đơn hàng |
| customer_id | INT | FK → customers(customer_id) | ID khách hàng |
| user_id | INT | FK → users(user_id) | ID nhân viên xử lý |
| order_date | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Ngày đặt hàng |
| total_amount | DECIMAL(12,2) | NOT NULL | Tổng tiền hàng |
| discount | DECIMAL(10,2) | DEFAULT 0 | Giảm giá |
| tax_amount | DECIMAL(10,2) | DEFAULT 0 | Tiền thuế |
| final_amount | DECIMAL(12,2) | NOT NULL | Tổng tiền cuối |
| payment_method | ENUM('cash','card','transfer') | NOT NULL | Phương thức TT |
| payment_status | ENUM('pending','paid','failed') | DEFAULT 'pending' | Trạng thái TT |
| order_status | ENUM('pending','processing','shipped','delivered','cancelled') | DEFAULT 'pending' | Trạng thái đơn |
| notes | TEXT | | Ghi chú |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Ngày tạo |

### 2.6. Bảng ORDER_ITEMS
| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| order_item_id | INT | PK, AUTO_INCREMENT | ID chi tiết đơn hàng |
| order_id | INT | FK → orders(order_id) | ID đơn hàng |
| product_id | INT | FK → products(product_id) | ID sản phẩm |
| quantity | INT | NOT NULL | Số lượng |
| unit_price | DECIMAL(10,2) | NOT NULL | Đơn giá |
| total_price | DECIMAL(12,2) | NOT NULL | Thành tiền |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Ngày tạo |

### 2.7. Bảng PAYMENTS
| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| payment_id | INT | PK, AUTO_INCREMENT | ID thanh toán |
| order_id | INT | FK → orders(order_id) | ID đơn hàng |
| amount | DECIMAL(12,2) | NOT NULL | Số tiền |
| payment_date | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Ngày thanh toán |
| payment_method | ENUM('cash','card','transfer') | NOT NULL | Phương thức |
| status | ENUM('success','failed','pending') | DEFAULT 'pending' | Trạng thái |
| notes | TEXT | | Ghi chú |

### 2.8. Bảng INVENTORY
| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| inventory_id | INT | PK, AUTO_INCREMENT | ID lịch sử kho |
| product_id | INT | FK → products(product_id) | ID sản phẩm |
| type | ENUM('import','export','adjust') | NOT NULL | Loại giao dịch |
| quantity | INT | NOT NULL | Số lượng (+/-) |
| notes | VARCHAR(255) | | Ghi chú |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Ngày tạo |
| created_by | INT | FK → users(user_id) | Người tạo |

## 3. RÀNG BUỘC TOÀN VẸN

### 3.1. Khóa chính (Primary Key)
- Mỗi bảng có một khóa chính duy nhất
- Sử dụng AUTO_INCREMENT cho ID

### 3.2. Khóa ngoại (Foreign Key)
- Đảm bảo tính toàn vẹn tham chiếu
- ON DELETE RESTRICT để bảo vệ dữ liệu
- ON UPDATE CASCADE để cập nhật đồng bộ

### 3.3. Ràng buộc dữ liệu
- Email và username phải duy nhất
- Giá tiền không được âm
- Số lượng tồn kho >= 0
- Ngày tạo không được null

### 3.4. Ràng buộc nghiệp vụ
- Tổng tiền đơn hàng = tổng tiền các item
- Không được bán khi hết hàng
- Chỉ admin mới có thể xóa dữ liệu quan trọng
