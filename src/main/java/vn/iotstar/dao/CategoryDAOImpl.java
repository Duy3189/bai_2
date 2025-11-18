package vn.iotstar.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import vn.iotstar.connection.DBConnect;
import vn.iotstar.model.Category;

public class CategoryDAOImpl implements CategoryDAO {

    @Override
    public void insert(Category category) {
        String sql = "INSERT INTO Categories(cateName, icons) VALUES (?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, category.getCateName());
            ps.setString(2, category.getIcons());
            ps.executeUpdate();
            
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi thêm danh mục", e);
        } finally {
            // Đóng resources
            try { if (ps != null) ps.close(); } catch (Exception e) { e.printStackTrace(); }
            DBConnect.closeConnection(conn);
        }
    }

    @Override
    public void update(Category category) {
        String sql = "UPDATE Categories SET cateName = ?, icons = ? WHERE cateId = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, category.getCateName());
            ps.setString(2, category.getIcons());
            ps.setInt(3, category.getCateId());
            ps.executeUpdate();
            
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi cập nhật danh mục", e);
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) { e.printStackTrace(); }
            DBConnect.closeConnection(conn);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM Categories WHERE cateId = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi xóa danh mục", e);
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) { e.printStackTrace(); }
            DBConnect.closeConnection(conn);
        }
    }

    @Override
    public Category findById(int id) {
        String sql = "SELECT * FROM Categories WHERE cateId = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                Category category = new Category();
                category.setCateId(rs.getInt("cateId"));
                category.setCateName(rs.getString("cateName"));
                category.setIcons(rs.getString("icons"));
                return category;
            }
            
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi tìm danh mục theo ID", e);
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
            try { if (ps != null) ps.close(); } catch (Exception e) { e.printStackTrace(); }
            DBConnect.closeConnection(conn);
        }
        return null;
    }

    @Override
    public List<Category> findAll() {
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT * FROM Categories ORDER BY cateId DESC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                Category category = new Category();
                category.setCateId(rs.getInt("cateId"));
                category.setCateName(rs.getString("cateName"));
                category.setIcons(rs.getString("icons"));
                categories.add(category);
            }
            
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi lấy danh sách danh mục", e);
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
            try { if (ps != null) ps.close(); } catch (Exception e) { e.printStackTrace(); }
            DBConnect.closeConnection(conn);
        }
        return categories;
    }

    @Override
    public List<Category> search(String keyword) {
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT * FROM Categories WHERE cateName LIKE ? ORDER BY cateId DESC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            rs = ps.executeQuery();
            
            while (rs.next()) {
                Category category = new Category();
                category.setCateId(rs.getInt("cateId"));
                category.setCateName(rs.getString("cateName"));
                category.setIcons(rs.getString("icons"));
                categories.add(category);
            }
            
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi tìm kiếm danh mục", e);
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
            try { if (ps != null) ps.close(); } catch (Exception e) { e.printStackTrace(); }
            DBConnect.closeConnection(conn);
        }
        return categories;
    }

    @Override
    public boolean existsByName(String name) {
        String sql = "SELECT COUNT(*) FROM Categories WHERE cateName = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi kiểm tra tên danh mục", e);
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
            try { if (ps != null) ps.close(); } catch (Exception e) { e.printStackTrace(); }
            DBConnect.closeConnection(conn);
        }
        return false;
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM Categories";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnect.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi đếm số lượng danh mục", e);
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
            try { if (ps != null) ps.close(); } catch (Exception e) { e.printStackTrace(); }
            DBConnect.closeConnection(conn);
        }
        return 0;
    }
}