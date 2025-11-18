package vn.iotstar.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

import vn.iotstar.service.UserService;
import vn.iotstar.service.UserServiceImpl;
import vn.iotstar.model.User;

@WebServlet(urlPatterns = "/login")
public class LoginController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final String LOGIN_VIEW = "/WEB-INF/views/login.jsp";
    private static final String HOME_PATH = "/home";
    private static final String ALERT_ATTRIBUTE = "alert";
    private static final String ACCOUNT_ATTRIBUTE = "account";
    
    private final UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        forwardToLoginPage(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        // Thiết lập encoding trước khi xử lý
        setCharacterEncoding(req, resp);
        
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (isInputInvalid(username, password)) {
            handleInvalidInput(req, resp, "Tài khoản hoặc mật khẩu không được rỗng");
            return;
        }

        try {
            User user = userService.login(username.trim(), password);
            handleLoginResult(user, req, resp);
        } catch (Exception e) {
            handleLoginError(req, resp, "Đã xảy ra lỗi trong quá trình đăng nhập");
        }
    }

    private void setCharacterEncoding(HttpServletRequest req, HttpServletResponse resp) 
            throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");
    }

    private boolean isInputInvalid(String username, String password) {
        return username == null || username.trim().isEmpty() || 
               password == null || password.isEmpty();
    }

    private void handleInvalidInput(HttpServletRequest req, HttpServletResponse resp, String message) 
            throws ServletException, IOException {
        req.setAttribute(ALERT_ATTRIBUTE, message);
        forwardToLoginPage(req, resp);
    }

    private void handleLoginResult(User user, HttpServletRequest req, HttpServletResponse resp) 
            throws IOException, ServletException {
        
        if (user != null) {
            createUserSession(user, req);
            redirectToHome(req, resp);
        } else {
            handleInvalidInput(req, resp, "Tài khoản hoặc mật khẩu không đúng");
        }
    }

    private void createUserSession(User user, HttpServletRequest req) {
        HttpSession session = req.getSession(true);
        session.setAttribute(ACCOUNT_ATTRIBUTE, user);
        
        // Thiết lập thời gian timeout cho session (tuỳ chọn)
        session.setMaxInactiveInterval(30 * 60); // 30 phút
    }

    private void redirectToHome(HttpServletRequest req, HttpServletResponse resp) 
            throws IOException {
        resp.sendRedirect(req.getContextPath() + HOME_PATH);
    }

    private void forwardToLoginPage(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        req.getRequestDispatcher(LOGIN_VIEW).forward(req, resp);
    }

    private void handleLoginError(HttpServletRequest req, HttpServletResponse resp, String message) 
            throws ServletException, IOException {
        req.setAttribute(ALERT_ATTRIBUTE, message);
        forwardToLoginPage(req, resp);
    }
}