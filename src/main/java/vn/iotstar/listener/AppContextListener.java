package vn.iotstar.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import vn.iotstar.connection.DBConnect;

@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext context = sce.getServletContext();

        String url = context.getInitParameter("db.url");
        String user = context.getInitParameter("db.user");
        String pass = context.getInitParameter("db.password");
        String driver = context.getInitParameter("db.driver");

        DBConnect.init(url, user, pass, driver);

        System.out.println("Database đã được khởi tạo thành công!");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Có thể đóng Connection Pool nếu dùng
    }
}
