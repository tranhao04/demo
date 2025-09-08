package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBContext {
    private static final String URL = "jdbc:sqlserver://LAPTOP-FVFI42HT:1433;databaseName=Bank;encrypt=true;TrustServerCertificate=true;";
    private static final String USER = "sa"; // Thay bằng tài khoản SQL Server của bạn
    private static final String PASSWORD = "123"; // Thay bằng mật khẩu của bạn

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Kết nối SQL Server thành công!");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }

    public static void main(String[] args) {
        Connection conn = DBContext.getConnection();
        if (conn != null) {
            System.out.println("Kết nối SQL Server thành công!");
        } else {
            System.out.println("Lỗi kết nối SQL Server!");
        }
    }
}
