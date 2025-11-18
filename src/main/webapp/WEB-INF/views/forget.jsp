<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Quên mật khẩu</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <form class="auth-form forget-form" action="${pageContext.request.contextPath}/forget" method="post">
        <h2>Quên mật khẩu</h2>
        <c:if test="${alert != null}">
            <c:set var="alertClass" value="${empty alertType ? 'alert-error' : alertType}" />
            <div class="alert ${alertClass}">${alert}</div>
        </c:if>
        <div class="form-group">
            <input type="email" name="email" placeholder="Nhập email của bạn" required>
        </div>
        <button type="submit" class="auth-btn">Gửi yêu cầu</button>

        <div class="auth-links">
            <a href="${pageContext.request.contextPath}/login" class="auth-link">Quay lại Đăng nhập</a>
        </div>
    </form>
</body>
</html>