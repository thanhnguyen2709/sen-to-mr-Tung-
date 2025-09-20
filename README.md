# 🏪 HỆ THỐNG QUẢN LÝ BÁN HÀNG (SALES MANAGEMENT SYSTEM)

## 📋 THÔNG TIN TỔNG QUAN

### Đề tài: Phân tích thiết kế hệ thống quản lý bán hàng
- **Môn học**: Phân tích thiết kế hệ thống thông tin
- **Công nghệ**: Spring Boot 3.x + MySQL 8.0 + React.js

## 🎯 CHỨC NĂNG CHÍNH

### 👤 Quản lý người dùng
- ✅ Đăng nhập/đăng xuất với 3 vai trò: Admin, Staff, Customer
- ✅ Phân quyền truy cập theo vai trò
- ✅ Quản lý thông tin cá nhân

### 📦 Quản lý sản phẩm  
- ✅ CRUD sản phẩm với thông tin chi tiết
- ✅ Phân loại theo danh mục
- ✅ Quản lý tồn kho, cảnh báo hàng sắp hết
- ✅ Upload hình ảnh sản phẩm

### 🛒 Quản lý đơn hàng
- ✅ Tạo đơn hàng mới với tính toán tự động
- ✅ Theo dõi trạng thái đơn hàng
- ✅ Quản lý thanh toán đa phương thức
- ✅ In hóa đơn và xuất báo cáo

### 👥 Quản lý khách hàng
- ✅ Thông tin khách hàng chi tiết
- ✅ Lịch sử mua hàng
- ✅ Chương trình khuyến mãi

### 📊 Báo cáo thống kê
- ✅ Dashboard với biểu đồ trực quan
- ✅ Báo cáo doanh thu theo thời gian
- ✅ Thống kê sản phẩm bán chạy
- ✅ Phân tích lợi nhuận

### 🚀 REST API hoàn chỉnh
- ✅ Authentication API (login, logout, validate token)
- ✅ Product API (CRUD, search, low stock, top selling)
- ✅ Order API (CRUD, payment processing)
- ✅ Customer API (CRUD, history)
- ✅ 30+ endpoints với documentation đầy đủ




### Backend
- **Spring Boot 3.x**: Framework chính
- **Spring Data JPA**: ORM và database access  
- **Spring Security**: Authentication và authorization
- **MySQL 8.0**: Cơ sở dữ liệu
- **Maven**: Build tool
- **Lombok**: Giảm boilerplate code



### Database
- **MySQL 8.0**: 8 tables normalized 3NF
- **Stored procedures**: Business logic
- **Triggers**: Tự động hóa
- **Views**: Truy vấn phức tạp

## 📁 CẤU TRÚC DỰ ÁN

```
d:\pttk\
├── 📄 README.md                          # File tổng quan
├── 📂 docs\                              # Tài liệu hoàn chỉnh (6 files)
│   ├── 01-yeu-cau-phan-tich.md          # Phân tích yêu cầu (15 điểm)
│   ├── 02-thiet-ke-he-thong.md          # Thiết kế hệ thống (35 điểm)  
│   ├── 03-thiet-ke-database.md          # Thiết kế CSDL
│   ├── 04-thiet-ke-giao-dien.md         # Thiết kế UI/UX
│   ├── 05-tai-lieu-api.md               # API Documentation
│   └── 06-phan-tich-uu-nhuoc-diem.md    # Phân tích ưu/nhược điểm (10 điểm)
├── 📂 backend\                           # Spring Boot API (30 điểm)
│   ├── 📄 pom.xml                        # Maven dependencies
│   └── 📂 src\main\java\com\salesmanagement\
│       ├── 📂 controller\                # REST Controllers (8 classes)
│       ├── 📂 service\                   # Business Logic (5 classes)
│       ├── 📂 repository\                # Data Access (5 interfaces)
│       ├── 📂 model\                     # Entity Classes (8 classes)
│       ├── 📂 dto\                       # DTOs (12 classes)
│       └── 📄 SalesManagementApplication.java
├── 📂 frontend-react/
├── src/
│   ├── components/           # Reusable UI components
│   │   ├── Common/          # LoadingPage, LoadingCard...
│   │   ├── Dashboard/       # StatCard, Charts...
│   │   └── Layout/          # DashboardLayout, Header...
│   ├── pages/               # Page components
│   │   ├── LoginPage.jsx    # Authentication
│   │   ├── DashboardPage.jsx # Main dashboard
│   │   ├── ProductsPage.jsx # Products management
│   │   ├── OrdersPage.jsx   # Orders management  
│   │   ├── CustomersPage.jsx # Customers management
│   │   ├── UsersPage.jsx    # Users management
│   │   └── ReportsPage.jsx  # Reports & analytics
│   ├── services/            # API layer
│   │   └── api.js           # All API endpoints
│   ├── hooks/               # Custom React hooks
│   │   └── useApi.js        # React Query hooks
│   ├── context/             # React contexts
│   │   └── AuthContext.jsx  # Authentication state
│   ├── utils/               # Helper functions
│   │   └── helpers.js       # Formatters, validators...
│   ├── App.jsx             # Main app component
│   └── main.jsx            # Entry point
└── package.json
```
└── 📂 database\                          # MySQL Scripts (10 điểm)
    ├── 📄 schema.sql                     # Database schema (8 tables)
    ├── 📄 data.sql                       # Sample data
    ├── 📄 procedures.sql                 # Stored procedures
    └── 📄 triggers.sql                   # Database triggers
```

## 🚀 HƯỚNG DẪN CÀI ĐẶT

### Yêu cầu hệ thống
- Java 17+
- MySQL 8.0+
- Maven 3.6+
- IDE (IntelliJ IDEA/Eclipse/VS Code)

### Cài đặt Backend
```bash
# Clone project
cd d:\pttk\backend

# Install dependencies
mvn clean install

# Configure database in application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/sales_management_db
spring.datasource.username=your_username
spring.datasource.password=your_password

# Run application
mvn spring-boot:run
```

### Cài đặt Database
```sql
-- Tạo database
CREATE DATABASE sales_management_db;

-- Import schema và data
mysql -u username -p sales_management_db < database/schema.sql
mysql -u username -p sales_management_db < database/data.sql
```

### Chạy Frontend
## 🚀 **Cài đặt & Chạy**

### **Yêu cầu hệ thống**
```bash
Node.js >= 20.19.0 (hiện tại đang dùng 20.17.0 - cần upgrade)
npm >= 10.0.0
```

### **Cài đặt dependencies**
```bash
cd frontend-react
npm install
```

### **Chạy development server**
```bash
npm run dev
```

### **Build production**
```bash
npm run build
```

## 🔧 **Cấu hình**

### **API Configuration**
File: `src/services/api.js`
```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

### **Environment Variables** 
Tạo file `.env`:
```bash
VITE_API_BASE_URL=http://localhost:8080/api
VITE_APP_NAME="Sales Management System"
```


