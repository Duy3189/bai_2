<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Upload File - Commons FileUpload</title>
    <style>
        .container { max-width: 600px; margin: 20px auto; padding: 20px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="file"], input[type="text"], textarea { 
            width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; 
        }
        .btn { 
            padding: 10px 20px; background: #007bff; color: white; 
            border: none; border-radius: 4px; cursor: pointer;
        }
        .btn:hover { background: #0056b3; }
        .success { color: #155724; background: #d4edda; border: 1px solid #c3e6cb; padding: 10px; margin-bottom: 15px; border-radius: 4px; }
        .error { color: #721c24; background: #f8d7da; border: 1px solid #f5c6cb; padding: 10px; margin-bottom: 15px; border-radius: 4px; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Upload File - Sử dụng Commons FileUpload</h2>
        
        <c:if test="${not empty success}">
            <div class="success">${success}</div>
        </c:if>
        
        <c:if test="${not empty error}">
            <div class="error">${error}</div>
        </c:if>
        
        <form method="post" action="${pageContext.request.contextPath}/admin/upload/commons" 
              enctype="multipart/form-data">
            
            <div class="form-group">
                <label for="file">Chọn file:</label>
                <input type="file" id="file" name="file" required />
            </div>

            <div class="form-group">
                <label for="description">Mô tả:</label>
                <input type="text" id="description" name="description" 
                       value="${description}" placeholder="Mô tả file" />
            </div>

            <button type="submit" class="btn">Upload File</button>
            <a href="${pageContext.request.contextPath}/admin" class="btn" style="background: #6c757d;">Quay lại</a>
        </form>
        
        <div style="margin-top: 20px;">
            <a href="${pageContext.request.contextPath}/admin/upload/multipart" class="btn" style="background: #28a745;">
                Thử phương pháp @MultipartConfig
            </a>
        </div>
    </div>
</body>
</html>