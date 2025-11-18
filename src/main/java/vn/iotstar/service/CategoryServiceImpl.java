package vn.iotstar.service;

import java.util.List;
import vn.iotstar.dao.CategoryDAO;
import vn.iotstar.dao.CategoryDAOImpl;
import vn.iotstar.model.Category;

public class CategoryServiceImpl implements CategoryService {
    
    private CategoryDAO categoryDAO = new CategoryDAOImpl();

    @Override
    public void insert(Category category) {
        try {
            // Validate trước khi insert
            String validationMessage = validateCategoryWithMessage(category);
            if (validationMessage != null) {
                throw new IllegalArgumentException(validationMessage);
            }
            
            // Kiểm tra trùng tên
            if (existsByName(category.getCateName())) {
                throw new IllegalArgumentException("Tên danh mục '" + category.getCateName() + "' đã tồn tại");
            }
            
            categoryDAO.insert(category);
            
        } catch (RuntimeException e) {
            throw new RuntimeException("Lỗi hệ thống khi thêm danh mục: " + e.getMessage(), e);
        }
    }

    @Override
    public void update(Category category) {
        try {
            // Validate trước khi update
            String validationMessage = validateCategoryWithMessage(category);
            if (validationMessage != null) {
                throw new IllegalArgumentException(validationMessage);
            }
            
            // Kiểm tra tồn tại
            Category existingCategory = findById(category.getCateId());
            if (existingCategory == null) {
                throw new IllegalArgumentException("Không tìm thấy danh mục với ID: " + category.getCateId());
            }
            
            // Kiểm tra trùng tên (chỉ khi tên thay đổi)
            if (!existingCategory.getCateName().equals(category.getCateName()) 
                && existsByName(category.getCateName())) {
                throw new IllegalArgumentException("Tên danh mục '" + category.getCateName() + "' đã tồn tại");
            }
            
            categoryDAO.update(category);
            
        } catch (RuntimeException e) {
            throw new RuntimeException("Lỗi hệ thống khi cập nhật danh mục: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(int id) {
        try {
            // Kiểm tra tồn tại trước khi xóa
            Category category = findById(id);
            if (category == null) {
                throw new IllegalArgumentException("Không tìm thấy danh mục với ID: " + id);
            }
            
            // TODO: Có thể thêm logic kiểm tra ràng buộc (ví dụ: có sản phẩm thuộc danh mục này không)
            // if (hasProducts(id)) {
            //     throw new IllegalArgumentException("Không thể xóa danh mục vì có sản phẩm đang sử dụng");
            // }
            
            categoryDAO.delete(id);
            
        } catch (RuntimeException e) {
            throw new RuntimeException("Lỗi hệ thống khi xóa danh mục: " + e.getMessage(), e);
        }
    }

    @Override
    public Category findById(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID danh mục không hợp lệ: " + id);
        }
        try {
            return categoryDAO.findById(id);
        } catch (RuntimeException e) {
            throw new RuntimeException("Lỗi hệ thống khi tìm danh mục: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Category> findAll() {
        try {
            return categoryDAO.findAll();
        } catch (RuntimeException e) {
            throw new RuntimeException("Lỗi hệ thống khi lấy danh sách danh mục: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Category> search(String keyword) {
        if (keyword == null) {
            return findAll();
        }
        
        String trimmedKeyword = keyword.trim();
        if (trimmedKeyword.isEmpty()) {
            return findAll();
        }
        
        try {
            return categoryDAO.search(trimmedKeyword);
        } catch (RuntimeException e) {
            throw new RuntimeException("Lỗi hệ thống khi tìm kiếm danh mục: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean existsByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        try {
            return categoryDAO.existsByName(name.trim());
        } catch (RuntimeException e) {
            throw new RuntimeException("Lỗi hệ thống khi kiểm tra tên danh mục: " + e.getMessage(), e);
        }
    }

    @Override
    public int count() {
        try {
            return categoryDAO.count();
        } catch (RuntimeException e) {
            throw new RuntimeException("Lỗi hệ thống khi đếm số lượng danh mục: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean validateCategory(Category category) {
        return validateCategoryWithMessage(category) == null;
    }

    @Override
    public String validateCategoryWithMessage(Category category) {
        if (category == null) {
            return "Danh mục không được null";
        }
        
        if (category.getCateName() == null || category.getCateName().trim().isEmpty()) {
            return "Tên danh mục không được để trống";
        }
        
        String trimmedName = category.getCateName().trim();
        if (trimmedName.length() < 2) {
            return "Tên danh mục phải có ít nhất 2 ký tự";
        }
        
        if (trimmedName.length() > 255) {
            return "Tên danh mục không được vượt quá 255 ký tự";
        }
        
        if (category.getIcons() != null && category.getIcons().length() > 100) {
            return "Icon không được vượt quá 100 ký tự";
        }
        
        return null; // null means valid
    }
}