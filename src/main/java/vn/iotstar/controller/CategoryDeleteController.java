package vn.iotstar.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstar.service.CategoryService;
import vn.iotstar.service.CategoryServiceImpl;

@WebServlet(urlPatterns = {"/admin/category/delete"})
public class CategoryDeleteController extends HttpServlet {
    
    private CategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String idParam = req.getParameter("id");
        
        if (idParam == null || idParam.isEmpty()) {
            req.getSession().setAttribute("error", "ID danh mục không hợp lệ");
            resp.sendRedirect(req.getContextPath() + "/admin/category/list");
            return;
        }
        
        try {
            int categoryId = Integer.parseInt(idParam);
            categoryService.delete(categoryId);
            
            req.getSession().setAttribute("success", "Xóa danh mục thành công!");
            
        } catch (NumberFormatException e) {
            req.getSession().setAttribute("error", "ID danh mục không hợp lệ");
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("error", "Lỗi khi xóa danh mục: " + e.getMessage());
        }
        
        resp.sendRedirect(req.getContextPath() + "/admin/category/list");
    }
}