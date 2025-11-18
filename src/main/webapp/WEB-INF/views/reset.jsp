<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Reset mật khẩu</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <form class="auth-form forget-form" action="${pageContext.request.contextPath}/reset" method="post">
        <h2>Reset mật khẩu</h2>
        <c:if test="${alert != null}">
            <c:set var="alertClass" value="${empty alertType ? 'alert-success' : alertType}" />
            <div class="alert ${alertClass}">${alert}</div>
        </c:if>
        <div class="form-group">
            <input type="password" name="newPassword" placeholder="Mật khẩu mới" required>
        </div>
        <div class="form-group">
            <input type="password" name="confirmPassword" placeholder="Xác nhận mật khẩu" required>
        </div>
        <button type="submit" class="auth-btn">Đặt lại mật khẩu</button>
        
        <div class="auth-links">
            <a href="${pageContext.request.contextPath}/login" class="auth-link">Quay lại Đăng nhập</a>
        </div>
    </form>
</body>
</html>