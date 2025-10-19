package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    private final String URL;
    private final String USER;
    private final String PASSWORD;

    public DatabaseManager(String url1, String user1, String password1) {
        URL = url1;
        USER = user1;
        PASSWORD = password1;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}