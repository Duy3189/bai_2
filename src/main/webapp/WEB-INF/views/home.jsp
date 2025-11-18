<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Trang chủ</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .home-container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
        }
        
        .welcome-section {
            background: linear-gradient(135deg, #667eea, #764ba2);
            color: white;
            padding: 40px;
            border-radius: 15px;
            text-align: center;
            margin-bottom: 30px;
        }
        
        .welcome-section h1 {
            font-size: 2.5em;
            margin-bottom: 10px;
        }
        
        .welcome-section p {
            font-size: 1.2em;
            opacity: 0.9;
        }
        
        .features-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 20px;
            margin-top: 30px;
        }
        
        .feature-card {
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            text-align: center;
            transition: transform 0.3s ease;
        }
        
        .feature-card:hover {
            transform: translateY(-5px);
        }
        
        .feature-icon {
            font-size: 3em;
            margin-bottom: 15px;
        }
        
        .feature-card h3 {
            color: #333;
            margin-bottom: 10px;
        }
        
        .feature-card p {
            color: #666;
            line-height: 1.6;
        }
        
        .user-info {
            background: white;
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 20px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        
        .nav-menu {
            display: flex;
            gap: 15px;
            margin-top: 20px;
            flex-wrap: wrap;
            justify-content: center;
        }
        
        .nav-btn {
            padding: 12px 25px;
            background: white;
            color: #667eea;
            text-decoration: none;
            border-radius: 8px;
            font-weight: 600;
            transition: all 0.3s ease;
            border: 2px solid #667eea;
        }
        
        .nav-btn:hover {
            background: #667eea;
            color: white;
        }
        
        .logout-btn {
            background: #dc3545;
            color: white;
            border: 2px solid #dc3545;
        }
        
        .logout-btn:hover {
            background: #c82333;
            border-color: #c82333;
        }
    </style>
</head>
<body>
    <div class="home-container">
        <!-- Welcome Section -->
        <div class="welcome-section">
            <h1>👋 Chào mừng trở lại!</h1>
            <p>Chúc bạn một ngày làm việc hiệu quả</p>
        </div>

        <!-- User Info -->
        <c:if test="${not empty account}">
            <div class="user-info">
                <h2>Thông tin tài khoản</h2>
                <c:if test="${not empty account.avatar}">
                    <div style="text-align:center;margin-bottom:15px;">
                        <img src="${pageContext.request.contextPath}/uploads/${account.avatar}" alt="Avatar" style="width:120px;height:120px;border-radius:50%;object-fit:cover;border:4px solid #667eea;">
                    </div>
                </c:if>
                <p><strong>Tên đăng nhập:</strong> ${account.userName}</p>
                <p><strong>Họ tên:</strong> ${account.fullName}</p>
                <p><strong>Email:</strong> ${account.email}</p>
                <p><strong>Số điện thoại:</strong> ${account.phone}</p>
            </div>
        </c:if>

        <!-- Navigation Menu -->
        <div class="nav-menu">
            <a href="${pageContext.request.contextPath}/admin/category/list" class="nav-btn">
                📁 Quản lý Danh mục
            </a>
            <a href="${pageContext.request.contextPath}/upload" class="nav-btn">
                🖼️ Thêm ảnh
            </a>
            <a href="${pageContext.request.contextPath}/logout" class="nav-btn logout-btn">
                🚪 Đăng xuất
            </a>
        </div>

        <!-- Features Grid -->
        <div class="features-grid">
            <div class="feature-card">
                <div class="feature-icon">📊</div>
                <h3>Quản lý Danh mục</h3>
                <p>Thêm, sửa, xóa và quản lý các danh mục sản phẩm trong hệ thống</p>
            </div>
            
            <div class="feature-card">
                <div class="feature-icon">🛒</div>
                <h3>Quản lý Sản phẩm</h3>
                <p>Quản lý kho hàng và thông tin sản phẩm một cách hiệu quả</p>
            </div>
            
            <div class="feature-card">
                <div class="feature-icon">👥</div>
                <h3>Quản lý Người dùng</h3>
                <p>Theo dõi và quản lý thông tin người dùng trong hệ thống</p>
            </div>
            
            <div class="feature-card">
                <div class="feature-icon">📈</div>
                <h3>Thống kê & Báo cáo</h3>
                <p>Xem báo cáo và thống kê hoạt động của hệ thống</p>
            </div>
        </div>
    </div>
</body>
</html>