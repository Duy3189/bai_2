package vn.iotstar.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
    private static String URL;
    private static String USER;
    private static String PASSWORD;
    private static String DRIVER;

    // Khởi tạo thông tin kết nối từ context parameters
    public static void init(String url, String user, String password, String driver) {
        URL = url;
        USER = user;
        PASSWORD = password;
        DRIVER = driver;
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("Không tìm thấy MySQL Driver: " + e.getMessage());
        }
    }

    public static Connection getConnection() {
        try {
            if (URL == null || USER == null || PASSWORD == null) {
                // Fallback values nếu chưa được khởi tạo
                URL = "jdbc:mysql://localhost:3306/login";
                USER = "root";
                PASSWORD = "12345";
                DRIVER = "com.mysql.cj.jdbc.Driver";
                Class.forName(DRIVER);
            }
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Lỗi kết nối database: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Lỗi đóng kết nối: " + e.getMessage());
            }
        }
    }
}
