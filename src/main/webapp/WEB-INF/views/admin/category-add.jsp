<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Thêm Danh mục</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">
    <style>
        .container {
            max-width: 600px;
            margin: 0 auto;
            padding: 20px;
        }
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: 600;
        }
        input[type="text"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 16px;
        }
        .btn {
            padding: 10px 20px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            text-decoration: none;
            display: inline-block;
        }
        .btn-primary {
            background: #007bff;
            color: white;
        }
        .btn-secondary {
            background: #6c757d;
            color: white;
        }
        .form-actions {
            display: flex;
            gap: 10px;
            margin-top: 20px;
        }
        .alert {
            padding: 10px;
            background: #f8d7da;
            color: #721c24;
            border-radius: 5px;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Thêm Danh mục Mới</h1>

        <c:if test="${not empty alert}">
            <div class="alert">${alert}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/admin/category/add" method="post">
            <div class="form-group">
                <label for="name">Tên danh mục:</label>
                <input type="text" id="name" name="name" required 
                       placeholder="Nhập tên danh mục">
            </div>
            
            <div class="form-group">
                <label for="icon">Icon (tên file):</label>
                <input type="text" id="icon" name="icon" 
                       placeholder="Ví dụ: phone-icon.png">
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Thêm danh mục</button>
                <a href="${pageContext.request.contextPath}/admin/category/list" 
                   class="btn btn-secondary">Quay lại</a>
            </div>
        </form>
    </div>
</body>
</html>