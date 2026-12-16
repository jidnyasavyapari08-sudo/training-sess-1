package com.academy.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/academy_db?useSSL=false&serverTimezone=UTC";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        String username = System.getenv("ACADEMY_DB_USERNAME");
        String password = System.getenv("ACADEMY_DB_PASSWORD");
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            throw new SQLException("Set ACADEMY_DB_USERNAME and ACADEMY_DB_PASSWORD before starting the application.");
        }

        String url = System.getenv("ACADEMY_DB_URL");
        if (url == null || url.isBlank()) {
            url = DEFAULT_URL;
        }
        return DriverManager.getConnection(url, username, password);
    }
}
