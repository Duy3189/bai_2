package vn.iotstar.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iotstar.service.UserService;
import vn.iotstar.service.UserServiceImpl;

import java.io.IOException;

@WebServlet(urlPatterns = "/forget")
public class ForgetPasswordController extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/forget.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");

        if(email == null || email.isEmpty()) {
            req.setAttribute("alert", "Email không được để trống");
            req.getRequestDispatcher("/WEB-INF/views/forget.jsp").forward(req, resp);
            return;
        }

        if(userService.checkExistEmail(email)) {
            HttpSession session = req.getSession(true);
            session.setAttribute("resetEmail", email);
            req.setAttribute("alert", "Email hợp lệ! Bạn có thể đặt lại mật khẩu");
            req.setAttribute("alertType", "alert-success");
            req.getRequestDispatcher("/WEB-INF/views/reset.jsp").forward(req, resp);
        } else {
            req.setAttribute("alert", "Email không tồn tại");
            req.setAttribute("alertType", "alert-error");
            req.getRequestDispatcher("/WEB-INF/views/forget.jsp").forward(req, resp);
        }
    }
}
