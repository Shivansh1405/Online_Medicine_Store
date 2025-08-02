package MyPackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    public static Connection getConnection() throws SQLException {
        try {
            // Explicitly load driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found.", e);
        }

        String url = "jdbc:mysql://127.0.0.1:3306/onlinemedicinestore?useSSL=false&allowPublicKeyRetrieval=true";
        String username = "root"; // your DB user
        String password = "MySQL@0000"; // your DB password

        return DriverManager.getConnection(url, username, password);
    }
}
