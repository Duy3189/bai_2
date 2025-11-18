package vn.iotstar.service;

import java.util.List;
import vn.iotstar.model.Category;

public interface CategoryService {
    void insert(Category category);
    void update(Category category);
    void delete(int id);
    Category findById(int id);
    List<Category> findAll();
    List<Category> search(String keyword);
    boolean existsByName(String name);
    int count();
    
    // Các phương thức mở rộng cho business logic
    boolean validateCategory(Category category);
    String validateCategoryWithMessage(Category category);
}