package vn.iotstar.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.fileupload2.jakarta.JakartaServletFileUpload;
import org.apache.commons.fileupload2.core.DiskFileItemFactory;
import org.apache.commons.fileupload2.core.FileItem;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

@WebServlet("/uploadCommons")
public class CommonsFileUploadController extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_DIRECTORY = "uploads";
    private static final int MEMORY_THRESHOLD = 1024 * 1024 * 3;  // 3MB
    private static final int MAX_FILE_SIZE = 1024 * 1024 * 10;     // 10MB
    private static final int MAX_REQUEST_SIZE = 1024 * 1024 * 50;  // 50MB

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/upload/upload-commons.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Kiểm tra request có phải là multipart
        if (!JakartaServletFileUpload.isMultipartContent(request)) {
            request.setAttribute("error", "Form phải có enctype=multipart/form-data");
            request.getRequestDispatcher("/WEB-INF/views/upload/upload-commons.jsp").forward(request, response);
            return;
        }

        // Cấu hình upload
        DiskFileItemFactory factory = DiskFileItemFactory.builder()
                .setBufferSize(MEMORY_THRESHOLD)
                .setPath(Path.of(System.getProperty("java.io.tmpdir")))
                .get();

        JakartaServletFileUpload upload = new JakartaServletFileUpload(factory);
        upload.setFileSizeMax(MAX_FILE_SIZE);
        upload.setSizeMax(MAX_REQUEST_SIZE);

        // Tạo thư mục upload
        String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIRECTORY;
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        try {
            // Parse request để lấy các file items
            List<FileItem> formItems = upload.parseRequest(request);
            
            if (formItems != null && formItems.size() > 0) {
                for (FileItem item : formItems) {
                    // Xử lý các field không phải là form field (file upload)
                    if (!item.isFormField()) {
                        String fileName = new File(item.getName()).getName();
                        String filePath = uploadPath + File.separator + fileName;
                        File storeFile = new File(filePath);
                        
                        // Lưu file trên server
                        item.write(storeFile.toPath());
                        request.setAttribute("success", "File " + fileName + " đã upload thành công!");
                    }
                }
            }
            if (request.getAttribute("success") == null) {
                request.setAttribute("success", "Upload thành công!");
            }
        } catch (Exception ex) {
            request.setAttribute("error", "Lỗi upload: " + ex.getMessage());
        }
        
        request.getRequestDispatcher("/WEB-INF/views/upload/upload-commons.jsp").forward(request, response);
    }
}