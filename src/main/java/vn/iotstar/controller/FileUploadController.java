package vn.iotstar.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@WebServlet("/upload")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
    maxFileSize = 1024 * 1024 * 10,       // 10MB
    maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class FileUploadController extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_DIRECTORY = "uploads";
    private static final String DEFAULT_FILENAME = "default.file";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        if (!ensureLoggedIn(request, response)) {
            return;
        }
        request.setAttribute("uploadedFiles", listUploadedFiles());
        request.getRequestDispatcher("/WEB-INF/views/upload/upload.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        if (!ensureLoggedIn(request, response)) {
            return;
        }
        
        List<String> savedFiles = new ArrayList<>();
        Path uploadPath = ensureUploadDirectory();

        try {
            for (Part part : request.getParts()) {
                String fileName = getFileName(part);
                if (!fileName.isEmpty() && !fileName.equals(DEFAULT_FILENAME)) {
                    Path target = uploadPath.resolve(fileName);
                    part.write(target.toString());
                    savedFiles.add(fileName);
                }
            }

            if (!savedFiles.isEmpty()) {
                request.setAttribute("success", "Đã upload thành công " + savedFiles.size() + " file.");
            } else {
                request.setAttribute("error", "Vui lòng chọn file để upload.");
            }
        } catch (Exception e) {
            request.setAttribute("error", "Lỗi upload file: " + e.getMessage());
        }

        request.setAttribute("uploadedFiles", listUploadedFiles());
        request.getRequestDispatcher("/WEB-INF/views/upload/upload.jsp").forward(request, response);
    }

    private String getFileName(Part part) {
        String submitted = part.getSubmittedFileName();
        if (submitted == null) {
            return DEFAULT_FILENAME;
        }
        String fileName = Path.of(submitted).getFileName().toString();
        return fileName.isEmpty() ? DEFAULT_FILENAME : fileName;
    }

    private Path ensureUploadDirectory() throws IOException {
        Path uploadPath = Path.of(getServletContext().getRealPath(""), UPLOAD_DIRECTORY);
        if (Files.notExists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        return uploadPath;
    }

    private List<String> listUploadedFiles() throws IOException {
        Path uploadPath = Path.of(getServletContext().getRealPath(""), UPLOAD_DIRECTORY);
        if (Files.notExists(uploadPath) || !Files.isDirectory(uploadPath)) {
            return Collections.emptyList();
        }
        List<String> files = new ArrayList<>();
        try (var stream = Files.list(uploadPath)) {
            stream.filter(Files::isRegularFile)
                  .map(path -> path.getFileName().toString())
                  .forEach(files::add);
        }
        Collections.sort(files);
        return files;
    }

    private boolean ensureLoggedIn(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("account") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }
        return true;
    }
}