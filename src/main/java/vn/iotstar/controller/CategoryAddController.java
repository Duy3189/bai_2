package vn.iotstar.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstar.model.Category;
import vn.iotstar.service.CategoryService;
import vn.iotstar.service.CategoryServiceImpl;

@WebServlet(urlPatterns = {"/admin/category/add"})
public class CategoryAddController extends HttpServlet {
    
    private CategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/admin/category-add.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        
        String name = req.getParameter("name");
        String icon = req.getParameter("icon");
        
        // Validate input
        if (name == null || name.trim().isEmpty()) {
            req.setAttribute("error", "Tên danh mục không được để trống");
            req.setAttribute("name", name);
            req.setAttribute("icon", icon);
            req.getRequestDispatcher("/WEB-INF/views/admin/category-add.jsp").forward(req, resp);
            return;
        }
        
        try {
            Category category = new Category();
            category.setCateName(name.trim());
            category.setIcons(icon != null ? icon.trim() : "");
            
            categoryService.insert(category);
            
            req.getSession().setAttribute("success", "Thêm danh mục '" + name + "' thành công!");
            resp.sendRedirect(req.getContextPath() + "/admin/category/list");
            
        } catch (IllegalArgumentException e) {
            // Lỗi validation từ service
            req.setAttribute("error", e.getMessage());
            req.setAttribute("name", name);
            req.setAttribute("icon", icon);
            req.getRequestDispatcher("/WEB-INF/views/admin/category-add.jsp").forward(req, resp);
            
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Lỗi hệ thống khi thêm danh mục: " + e.getMessage());
            req.setAttribute("name", name);
            req.setAttribute("icon", icon);
            req.getRequestDispatcher("/WEB-INF/views/admin/category-add.jsp").forward(req, resp);
        }
    }
}