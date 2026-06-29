package at.htl.theater.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DB {
    private static final String URL = env("THEATER_DB_URL",
            "jdbc:mysql://localhost:3306/theater_prj4?useSSL=false&serverTimezone=Europe/Vienna&allowPublicKeyRetrieval=true&characterEncoding=utf8");
    private static final String USER = env("THEATER_DB_USER", "theater_user");
    private static final String PASSWORD = env("THEATER_DB_PASSWORD", "theater_pw");

    private DB() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
