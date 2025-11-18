<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Upload Files - Buoi3</title>
    <style>
        /* Similar modern styles as index.jsp */
        body {
            font-family: 'Inter', sans-serif;
            background: linear-gradient(135deg, #2563eb, #7c3aed);
            min-height: 100vh;
            padding: 2rem;
            color: white;
        }
        
        .container {
            max-width: 600px;
            margin: 0 auto;
            background: rgba(255, 255, 255, 0.1);
            backdrop-filter: blur(20px);
            padding: 2rem;
            border-radius: 20px;
            border: 1px solid rgba(255, 255, 255, 0.2);
        }
        
        .alert {
            padding: 1rem;
            border-radius: 10px;
            margin-bottom: 1rem;
        }
        
        .alert-success {
            background: rgba(16, 185, 129, 0.2);
            border: 1px solid rgba(16, 185, 129, 0.5);
        }
        
        .alert-error {
            background: rgba(239, 68, 68, 0.2);
            border: 1px solid rgba(239, 68, 68, 0.5);
        }
        
        .form-group {
            margin-bottom: 1.5rem;
        }
        
        label {
            display: block;
            margin-bottom: 0.5rem;
            font-weight: 600;
        }
        
        input[type="file"], input[type="text"] {
            width: 100%;
            padding: 12px;
            border: 2px solid rgba(255, 255, 255, 0.3);
            border-radius: 10px;
            background: rgba(255, 255, 255, 0.1);
            color: white;
            font-size: 1rem;
        }
        
        input::file-selector-button {
            background: rgba(255, 255, 255, 0.2);
            color: white;
            border: none;
            padding: 8px 16px;
            border-radius: 5px;
            margin-right: 1rem;
            cursor: pointer;
        }
        
        .btn {
            padding: 12px 24px;
            background: rgba(255, 255, 255, 0.2);
            color: white;
            border: 2px solid rgba(255, 255, 255, 0.3);
            border-radius: 50px;
            cursor: pointer;
            font-size: 1rem;
            font-weight: 600;
            transition: all 0.3s ease;
        }
        
        .btn:hover {
            background: rgba(255, 255, 255, 0.3);
            transform: translateY(-2px);
        }
        
        .back-link {
            display: inline-block;
            margin-top: 1rem;
            color: white;
            text-decoration: none;
            opacity: 0.8;
        }
        
        .back-link:hover {
            opacity: 1;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>📤 Upload Files</h1>
        <p>Upload files using Jakarta EE Multipart</p>
        
        <c:if test="${not empty success}">
            <div class="alert alert-success">
                ${success}
            </div>
        </c:if>
        
        <c:if test="${not empty error}">
            <div class="alert alert-error">
                ${error}
            </div>
        </c:if>
        
        <form method="post" action="${pageContext.request.contextPath}/upload" 
              enctype="multipart/form-data">
            
            <div class="form-group">
                <label for="file">Chọn file:</label>
                <input type="file" id="file" name="file" required multiple />
            </div>

            <div class="form-group">
                <label for="description">Mô tả (tùy chọn):</label>
                <input type="text" id="description" name="description" 
                       placeholder="Mô tả về file..." />
            </div>

            <button type="submit" class="btn">🚀 Upload Files</button>
        </form>
        
        <c:if test="${not empty uploadedFiles}">
            <div style="margin-top:2rem;">
                <h2 style="margin-bottom:1rem;">Ảnh đã upload</h2>
                <div style="display:grid;grid-template-columns:repeat(auto-fit,minmax(140px,1fr));gap:1rem;">
                    <c:forEach var="file" items="${uploadedFiles}">
                        <div style="background:rgba(0,0,0,0.2);padding:0.75rem;border-radius:10px;text-align:center;">
                            <c:set var="fileUrl" value="${pageContext.request.contextPath}/uploads/${file}" />
                            <c:set var="lowerName" value="${fn:toLowerCase(file)}" />
                            <c:if test="${fn:endsWith(lowerName, '.jpg') or fn:endsWith(lowerName, '.jpeg') or fn:endsWith(lowerName, '.png') or fn:endsWith(lowerName, '.gif')}">
                                <img src="${fileUrl}" alt="${file}" style="width:100%;height:120px;object-fit:cover;border-radius:8px;margin-bottom:8px;">
                            </c:if>
                            <div style="font-size:0.9rem;word-break:break-word;">${file}</div>
                            <a href="${fileUrl}" target="_blank" style="display:block;margin-top:6px;color:#a5b4fc;">Xem</a>
                        </div>
                    </c:forEach>
                </div>
            </div>
        </c:if>
        
        <a href="${pageContext.request.contextPath}/" class="back-link">
            ← Quay lại trang chủ
        </a>
    </div>
</body>
</html>