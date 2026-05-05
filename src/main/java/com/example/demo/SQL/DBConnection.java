package com.example.demo.SQL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Port 5432 is the default we saw in your pgAdmin setup
    private static final String URL = "jdbc:postgresql://localhost:5432/vehicle-system";
    private static final String USER = "postgres";
    private static final String PASS = "901018"; // Use the password you set in pgAdmin

    public static Connection getConnection() throws SQLException {
        try {
            // Loading the driver is optional in newer JDBC versions but good for safety
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }
}