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

@WebServlet(urlPatterns = {"/admin/category/edit"})
public class CategoryEditController extends HttpServlet {
    
    private CategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String idParam = req.getParameter("id");
        
        if (idParam == null || idParam.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/admin/category/list");
            return;
        }
        
        try {
            int categoryId = Integer.parseInt(idParam);
            Category category = categoryService.findById(categoryId);
            
            if (category == null) {
                req.getSession().setAttribute("error", "Không tìm thấy danh mục");
                resp.sendRedirect(req.getContextPath() + "/admin/category/list");
                return;
            }
            
            req.setAttribute("category", category);
            req.getRequestDispatcher("/WEB-INF/views/admin/category-edit.jsp").forward(req, resp);
            
        } catch (NumberFormatException e) {
            req.getSession().setAttribute("error", "ID danh mục không hợp lệ");
            resp.sendRedirect(req.getContextPath() + "/admin/category/list");
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("error", "Lỗi khi tải thông tin danh mục");
            resp.sendRedirect(req.getContextPath() + "/admin/category/list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        
        String idParam = req.getParameter("id");
        String name = req.getParameter("name");
        String icon = req.getParameter("icon");
        
        // Validate input
        if (idParam == null || idParam.isEmpty() || name == null || name.trim().isEmpty()) {
            req.setAttribute("error", "Thông tin không hợp lệ");
            req.getRequestDispatcher("/WEB-INF/views/admin/category-edit.jsp").forward(req, resp);
            return;
        }
        
        try {
            int categoryId = Integer.parseInt(idParam);
            
            Category category = new Category();
            category.setCateId(categoryId);
            category.setCateName(name.trim());
            category.setIcons(icon != null ? icon.trim() : "");
            
            categoryService.update(category);
            
            req.getSession().setAttribute("success", "Cập nhật danh mục thành công!");
            resp.sendRedirect(req.getContextPath() + "/admin/category/list");
            
        } catch (NumberFormatException e) {
            req.setAttribute("error", "ID danh mục không hợp lệ");
            req.getRequestDispatcher("/WEB-INF/views/admin/category-edit.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Lỗi khi cập nhật danh mục: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/admin/category-edit.jsp").forward(req, resp);
        }
    }
}