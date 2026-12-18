package com.cms.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/complaint_management?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    public static Connection getConnection() throws SQLException {
        String url = setting("CMS_DB_URL", "cms.db.url", DEFAULT_URL);
        String username = setting("CMS_DB_USER", "cms.db.user", "root");
        String password = setting("CMS_DB_PASSWORD", "cms.db.password", "");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found. Add MySQL Connector/J to the application.", e);
        }
        if (password.isEmpty()) {
            throw new SQLException("Database password is not configured. Set CMS_DB_PASSWORD or -Dcms.db.password.");
        }
        return DriverManager.getConnection(url, username, password);
    }

    private static String setting(String env, String property, String fallback) {
        String value = System.getenv(env);
        if (value == null || value.trim().isEmpty()) value = System.getProperty(property);
        return value == null || value.trim().isEmpty() ? fallback : value.trim();
    }
}
