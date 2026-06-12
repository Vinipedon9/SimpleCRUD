package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectionFactory {

    public static Connection getConnection() {
        try {
            final String url = "jdbc:mysql://localhost:3306/jdbc_pratice";
            final String user = "root";
            final String password = "12345678";

            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
