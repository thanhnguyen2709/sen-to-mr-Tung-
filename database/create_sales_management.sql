-- =============================================
-- HỆ THỐNG QUẢN LÝ BÁN HÀNG - DATABASE SCRIPT
-- Tạo và khởi tạo dữ liệu cho hệ thống
-- =============================================

-- Tạo database với tên sales_management (phù hợp với Spring Boot config)
DROP DATABASE IF EXISTS sales_management;
CREATE DATABASE sales_management
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE sales_management;

-- =============================================
-- TẠO CÁC BẢNG
-- =============================================

-- Bảng USERS - Người dùng hệ thống
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    role ENUM('ADMIN', 'STAFF', 'CUSTOMER') NOT NULL,
    status ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Bảng CATEGORIES - Danh mục sản phẩm
CREATE TABLE categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    status ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Bảng PRODUCTS - Sản phẩm
CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    category_id INT,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    cost_price DECIMAL(10,2),
    stock_qty INT DEFAULT 0,
    min_stock INT DEFAULT 0,
    status ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE',
    image_url VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(category_id) ON DELETE SET NULL
);

-- Bảng CUSTOMERS - Thông tin khách hàng
CREATE TABLE customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    address VARCHAR(255),
    city VARCHAR(50),
    district VARCHAR(50),
    customer_type ENUM('REGULAR', 'VIP') DEFAULT 'REGULAR',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Bảng ORDERS - Đơn hàng
CREATE TABLE orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT,
    user_id INT,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(12,2) NOT NULL,
    discount DECIMAL(10,2) DEFAULT 0,
    tax_amount DECIMAL(10,2) DEFAULT 0,
    final_amount DECIMAL(12,2) NOT NULL,
    payment_method ENUM('CASH', 'CARD', 'TRANSFER') NOT NULL,
    payment_status ENUM('PENDING', 'PAID', 'FAILED') DEFAULT 'PENDING',
    order_status ENUM('PENDING', 'PROCESSING', 'SHIPPED', 'DELIVERED', 'CANCELLED') DEFAULT 'PENDING',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE SET NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE SET NULL
);

-- Bảng ORDER_ITEMS - Chi tiết đơn hàng
CREATE TABLE order_items (
    order_item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    total_price DECIMAL(12,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE CASCADE
);

-- Bảng PAYMENTS - Thanh toán (thêm cột created_at)
CREATE TABLE payments (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    payment_method ENUM('CASH', 'CARD', 'TRANSFER') NOT NULL,
    status ENUM('SUCCESS', 'FAILED', 'PENDING') DEFAULT 'PENDING',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE
);

-- Bảng INVENTORY - Lịch sử xuất nhập kho
CREATE TABLE inventory (
    inventory_id INT PRIMARY KEY AUTO_INCREMENT,
    product_id INT NOT NULL,
    type ENUM('IMPORT', 'EXPORT', 'ADJUST') NOT NULL,
    quantity INT NOT NULL,
    notes VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by INT,
    FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE CASCADE,
    FOREIGN KEY (created_by) REFERENCES users(user_id) ON DELETE SET NULL
);

-- =============================================
-- TẠO INDEX ĐỂ TỐI ƯU TRUY VẤN
-- =============================================

-- Index cho bảng users
CREATE INDEX idx_users_username ON users(username);
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_role ON users(role);

-- Index cho bảng products
CREATE INDEX idx_products_category ON products(category_id);
CREATE INDEX idx_products_name ON products(name);
CREATE INDEX idx_products_status ON products(status);

-- Index cho bảng orders
CREATE INDEX idx_orders_customer ON orders(customer_id);
CREATE INDEX idx_orders_date ON orders(order_date);
CREATE INDEX idx_orders_status ON orders(order_status);

-- Index cho bảng order_items
CREATE INDEX idx_order_items_order ON order_items(order_id);
CREATE INDEX idx_order_items_product ON order_items(product_id);

-- =============================================
-- KHỞI TẠO DỮ LIỆU MẪU (với enum UPPERCASE)
-- =============================================

-- Thêm dữ liệu users (role sử dụng UPPERCASE)
INSERT INTO users (username, password, full_name, email, phone, role, status) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMye7I6KHJd.x.C1YKZFRg/KWzjWy2B7zE2', 'Quản trị viên', 'admin@salesystem.com', '0901234567', 'ADMIN', 'ACTIVE'),
('staff01', '$2a$10$N9qo8uLOickgx2ZMRZoMye7I6KHJd.x.C1YKZFRg/KWzjWy2B7zE2', 'Nguyễn Văn A', 'staff01@salesystem.com', '0901234568', 'STAFF', 'ACTIVE'),
('staff02', '$2a$10$N9qo8uLOickgx2ZMRZoMye7I6KHJd.x.C1YKZFRg/KWzjWy2B7zE2', 'Trần Thị B', 'staff02@salesystem.com', '0901234569', 'STAFF', 'ACTIVE'),
('customer01', '$2a$10$N9qo8uLOickgx2ZMRZoMye7I6KHJd.x.C1YKZFRg/KWzjWy2B7zE2', 'Lê Văn C', 'customer01@gmail.com', '0901234570', 'CUSTOMER', 'ACTIVE'),
('customer02', '$2a$10$N9qo8uLOickgx2ZMRZoMye7I6KHJd.x.C1YKZFRg/KWzjWy2B7zE2', 'Phạm Thị D', 'customer02@gmail.com', '0901234571', 'CUSTOMER', 'ACTIVE');

-- Thêm dữ liệu categories
INSERT INTO categories (name, description, status) VALUES
('Điện thoại', 'Điện thoại di động các loại', 'ACTIVE'),
('Laptop', 'Máy tính xách tay', 'ACTIVE'),
('Phụ kiện', 'Phụ kiện điện tử', 'ACTIVE'),
('Tablet', 'Máy tính bảng', 'ACTIVE'),
('Đồng hồ thông minh', 'Smart watch các loại', 'ACTIVE');

-- Thêm dữ liệu products
INSERT INTO products (category_id, name, description, price, cost_price, stock_qty, min_stock, status, image_url) VALUES
(1, 'iPhone 15 Pro Max', 'iPhone 15 Pro Max 256GB Natural Titanium', 34990000, 31000000, 50, 10, 'ACTIVE', '/images/iphone15promax.jpg'),
(1, 'Samsung Galaxy S24 Ultra', 'Samsung Galaxy S24 Ultra 512GB Titanium Gray', 31990000, 28000000, 30, 5, 'ACTIVE', '/images/galaxys24ultra.jpg'),
(2, 'MacBook Pro M3', 'MacBook Pro 14 inch M3 chip 512GB SSD', 52990000, 48000000, 25, 5, 'ACTIVE', '/images/macbookprom3.jpg'),
(2, 'Dell XPS 13', 'Dell XPS 13 i7-13700H 16GB RAM 512GB SSD', 28990000, 25000000, 20, 3, 'ACTIVE', '/images/dellxps13.jpg'),
(3, 'AirPods Pro 2', 'Apple AirPods Pro 2nd generation USB-C', 6490000, 5500000, 100, 20, 'ACTIVE', '/images/airpodspro2.jpg'),
(3, 'Magic Mouse', 'Apple Magic Mouse White', 2290000, 1800000, 60, 10, 'ACTIVE', '/images/magicmouse.jpg'),
(4, 'iPad Pro 12.9', 'iPad Pro 12.9 inch M2 chip 128GB WiFi', 28990000, 25000000, 15, 5, 'ACTIVE', '/images/ipadpro129.jpg'),
(5, 'Apple Watch Series 9', 'Apple Watch Series 9 GPS 45mm', 10990000, 9000000, 40, 8, 'ACTIVE', '/images/applewatch9.jpg');

-- Thêm dữ liệu customers
INSERT INTO customers (user_id, address, city, district, customer_type) VALUES
(4, '123 Nguyễn Huệ, Phường Bến Nghé', 'Hồ Chí Minh', 'Quận 1', 'VIP'),
(5, '456 Lê Lợi, Phường Bến Thành', 'Hồ Chí Minh', 'Quận 1', 'REGULAR');

-- Thêm dữ liệu orders mẫu
INSERT INTO orders (customer_id, user_id, total_amount, discount, tax_amount, final_amount, payment_method, payment_status, order_status, notes) VALUES
(1, 2, 34990000, 1000000, 3399000, 37389000, 'CARD', 'PAID', 'DELIVERED', 'Khách hàng VIP - Giảm giá 1 triệu'),
(2, 2, 6490000, 0, 649000, 7139000, 'CASH', 'PAID', 'DELIVERED', 'Thanh toán tiền mặt'),
(1, 3, 52990000, 2000000, 5099000, 56089000, 'TRANSFER', 'PAID', 'PROCESSING', 'Chuyển khoản - Khách VIP');

-- Thêm dữ liệu order_items
INSERT INTO order_items (order_id, product_id, quantity, unit_price, total_price) VALUES
(1, 1, 1, 34990000, 34990000),
(2, 5, 1, 6490000, 6490000),
(3, 3, 1, 52990000, 52990000);

-- Thêm dữ liệu payments
INSERT INTO payments (order_id, amount, payment_method, status, notes) VALUES
(1, 37389000, 'CARD', 'SUCCESS', 'Thanh toán thẻ tín dụng'),
(2, 7139000, 'CASH', 'SUCCESS', 'Thanh toán tiền mặt'),
(3, 56089000, 'TRANSFER', 'SUCCESS', 'Chuyển khoản ngân hàng');

-- Thêm dữ liệu inventory (lịch sử xuất nhập kho)
INSERT INTO inventory (product_id, type, quantity, notes, created_by) VALUES
(1, 'IMPORT', 50, 'Nhập kho đầu kỳ', 1),
(2, 'IMPORT', 30, 'Nhập kho đầu kỳ', 1),
(3, 'IMPORT', 25, 'Nhập kho đầu kỳ', 1),
(1, 'EXPORT', -1, 'Bán cho khách hàng - Đơn hàng #1', 2),
(5, 'EXPORT', -1, 'Bán cho khách hàng - Đơn hàng #2', 2),
(3, 'EXPORT', -1, 'Bán cho khách hàng - Đơn hàng #3', 3);

-- =============================================
-- HOÀN THÀNH
-- =============================================
SELECT 'Database sales_management đã được tạo thành công với enum UPPERCASE!' as message;