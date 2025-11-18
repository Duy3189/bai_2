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

@WebServlet(urlPatterns = "/reset")
public class ResetPasswordController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final String RESET_VIEW = "/WEB-INF/views/reset.jsp";
    private static final String ALERT_ATTRIBUTE = "alert";

    private final UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher(RESET_VIEW).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String newPassword = req.getParameter("newPassword");
        String confirmPassword = req.getParameter("confirmPassword");

        if (newPassword == null || confirmPassword == null || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            req.setAttribute(ALERT_ATTRIBUTE, "Mật khẩu không được để trống");
            req.setAttribute("alertType", "alert-error");
            req.getRequestDispatcher(RESET_VIEW).forward(req, resp);
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            req.setAttribute(ALERT_ATTRIBUTE, "Mật khẩu xác nhận không trùng khớp");
            req.setAttribute("alertType", "alert-error");
            req.getRequestDispatcher(RESET_VIEW).forward(req, resp);
            return;
        }

        HttpSession session = req.getSession(false);
        String email = session != null ? (String) session.getAttribute("resetEmail") : null;
        if (email == null) {
            req.setAttribute(ALERT_ATTRIBUTE, "Vui lòng nhập email cần reset trước");
            req.setAttribute("alertType", "alert-error");
            req.getRequestDispatcher(RESET_VIEW).forward(req, resp);
            return;
        }

        boolean updated = userService.updatePassword(email, newPassword);
        if (updated) {
            session.removeAttribute("resetEmail");
            req.setAttribute(ALERT_ATTRIBUTE, "Đặt lại mật khẩu thành công! Vui lòng đăng nhập lại.");
            req.setAttribute("alertType", "alert-success");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        } else {
            req.setAttribute(ALERT_ATTRIBUTE, "Không thể cập nhật mật khẩu. Vui lòng thử lại sau.");
            req.setAttribute("alertType", "alert-error");
            req.getRequestDispatcher(RESET_VIEW).forward(req, resp);
        }
    }
}

