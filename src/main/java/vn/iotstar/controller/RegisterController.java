package vn.iotstar.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import vn.iotstar.service.UserService;
import vn.iotstar.service.UserServiceImpl;
import vn.iotstar.model.User;

@WebServlet(urlPatterns = "/register")
public class RegisterController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final String REGISTER_VIEW = "/WEB-INF/views/register.jsp";
    private static final String LOGIN_PATH = "/login";
    private static final String ALERT_ATTRIBUTE = "alert";
    
    private final UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        try {
            req.getRequestDispatcher(REGISTER_VIEW).forward(req, resp);
        } catch (Exception e) {
            handleError(resp, "Error loading registration page", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        setCharacterEncoding(req, resp);
        
        try {
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            String email = req.getParameter("email");
            String fullname = req.getParameter("fullname");
            String phone = req.getParameter("phone");

            // Validate input
            ValidationResult validation = validateInput(username, password, email, fullname, phone);
            if (!validation.isValid()) {
                setAlertAndForward(req, resp, validation.getMessage());
                return;
            }

            // Process registration
            processRegistration(username, password, email, fullname, phone, req, resp);
            
        } catch (Exception e) {
            handleError(resp, "System error during registration", e);
        }
    }

    private void setCharacterEncoding(HttpServletRequest req, HttpServletResponse resp) {
        try {
            req.setCharacterEncoding("UTF-8");
            resp.setCharacterEncoding("UTF-8");
            resp.setContentType("text/html; charset=UTF-8");
        } catch (Exception e) {
            // Log warning but continue
            System.err.println("Warning: Could not set character encoding");
        }
    }

    private ValidationResult validateInput(String username, String password, 
                                         String email, String fullname, String phone) {
        
        if (username == null || username.trim().isEmpty() ||
            password == null || password.isEmpty() ||
            email == null || email.trim().isEmpty() ||
            fullname == null || fullname.trim().isEmpty()) {
            
            return ValidationResult.invalid("Vui lòng điền đầy đủ thông tin bắt buộc");
        }

        // Trim values
        username = username.trim();
        email = email.trim();
        fullname = fullname.trim();
        phone = phone != null ? phone.trim() : "";

        // Validate email format
        if (!isValidEmail(email)) {
            return ValidationResult.invalid("Email không hợp lệ");
        }

        // Validate username format (alphanumeric, 3-20 chars)
        if (!isValidUsername(username)) {
            return ValidationResult.invalid("Tài khoản phải từ 3-20 ký tự và chỉ chứa chữ cái và số");
        }

        // Validate password strength
        if (password.length() < 6) {
            return ValidationResult.invalid("Mật khẩu phải có ít nhất 6 ký tự");
        }

        return ValidationResult.valid();
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return email.matches(emailRegex);
    }

    private boolean isValidUsername(String username) {
        String usernameRegex = "^[a-zA-Z0-9]{3,20}$";
        return username.matches(usernameRegex);
    }

    private void processRegistration(String username, String password, String email,
                                   String fullname, String phone, HttpServletRequest req, 
                                   HttpServletResponse resp) throws ServletException, IOException {
        
        String alertMsg;

        // Check existing user
        if (userService.checkExistEmail(email)) {
            alertMsg = "Email đã tồn tại! Vui lòng sử dụng email khác.";
        } else if (userService.checkExistUsername(username)) {
            alertMsg = "Tài khoản đã tồn tại! Vui lòng chọn tài khoản khác.";
        } else {
            // Attempt registration
            boolean success = userService.register(username, password, email, fullname, phone);
            if (success) {
                resp.sendRedirect(req.getContextPath() + LOGIN_PATH);
                return;
            } else {
                alertMsg = "Lỗi hệ thống! Vui lòng thử lại sau.";
            }
        }

        setAlertAndForward(req, resp, alertMsg);
    }

    private void setAlertAndForward(HttpServletRequest req, HttpServletResponse resp, String message) 
            throws ServletException, IOException {
        req.setAttribute(ALERT_ATTRIBUTE, message);
        req.getRequestDispatcher(REGISTER_VIEW).forward(req, resp);
    }

    private void handleError(HttpServletResponse resp, String message, Exception e) 
            throws IOException {
        System.err.println(message + ": " + e.getMessage());
        e.printStackTrace();
        resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, message);
    }

    // Helper class for validation results
    private static class ValidationResult {
        private final boolean valid;
        private final String message;

        private ValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }

        public static ValidationResult valid() {
            return new ValidationResult(true, null);
        }

        public static ValidationResult invalid(String message) {
            return new ValidationResult(false, message);
        }

        public boolean isValid() {
            return valid;
        }

        public String getMessage() {
            return message;
        }
    }
}