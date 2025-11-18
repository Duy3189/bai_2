<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Đăng nhập</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <form class="auth-form login-form" action="${pageContext.request.contextPath}/login" method="post">
        <h2>Đăng nhập</h2>
        <c:if test="${alert != null}">
            <c:set var="alertClass" value="${empty alertType ? 'alert-error' : alertType}" />
            <div class="alert ${alertClass}">${alert}</div>
        </c:if>
        <div class="form-group">
            <input type="text" name="username" placeholder="Tài khoản" required>
        </div>
        <div class="form-group">
            <input type="password" name="password" placeholder="Mật khẩu" required>
        </div>
        <button type="submit" class="auth-btn">Đăng nhập</button>

        <div class="auth-links">
            <a href="${pageContext.request.contextPath}/forget" class="auth-link">Quên mật khẩu?</a>
            <a href="${pageContext.request.contextPath}/register" class="auth-link">Chưa có tài khoản? Đăng ký ngay</a>
        </div>
    </form>
</body>
</html>