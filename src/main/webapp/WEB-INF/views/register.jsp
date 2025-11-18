<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Đăng ký</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <form class="auth-form register-form" action="${pageContext.request.contextPath}/register" method="post">
        <h2>Tạo tài khoản mới</h2>
        <c:if test="${alert != null}">
            <div class="alert alert-error">${alert}</div>
        </c:if>
        <div class="form-group">
            <input type="text" name="username" placeholder="Tài khoản" required>
        </div>
        <div class="form-group">
            <input type="password" name="password" placeholder="Mật khẩu" required>
        </div>
        <div class="form-group">
            <input type="email" name="email" placeholder="Email" required>
        </div>
        <div class="form-group">
            <input type="text" name="fullname" placeholder="Họ và tên" required>
        </div>
        <div class="form-group">
            <input type="text" name="phone" placeholder="Số điện thoại" required>
        </div>
        <button type="submit" class="auth-btn">Đăng ký</button>

        <div class="auth-links">
            <a href="${pageContext.request.contextPath}/login" class="auth-link">Đã có tài khoản? Đăng nhập</a>
        </div>
    </form>
</body>
</html>