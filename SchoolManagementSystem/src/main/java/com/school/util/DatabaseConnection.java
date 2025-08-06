package com.school.util;

import java.sql.*;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

/**
 * Database Connection Utility Class
 * Handles database connections using JDBC
 */
public class DatabaseConnection {
    
    private static final String DB_URL = "jdbc:mysql://localhost:3306/school_management";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "password"; // Change this to your MySQL password
    
    private static Connection connection = null;
    
    /**
     * Get database connection
     * @return Connection object
     */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Load MySQL JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                // Create connection
                connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
                System.out.println("Database connection established successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Failed to create database connection!");
            e.printStackTrace();
        }
        return connection;
    }
    
    /**
     * Close database connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed successfully!");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection!");
            e.printStackTrace();
        }
    }
    
    /**
     * Test database connection
     * @return true if connection is successful, false otherwise
     */
    public static boolean testConnection() {
        try {
            Connection testConn = getConnection();
            if (testConn != null && !testConn.isClosed()) {
                System.out.println("Database connection test successful!");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Database connection test failed!");
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Execute SQL script from file
     * @param scriptPath path to SQL script file
     */
    public static void executeScript(String scriptPath) {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Read SQL script from resources
            InputStream inputStream = DatabaseConnection.class.getClassLoader()
                    .getResourceAsStream(scriptPath);
            
            if (inputStream == null) {
                System.err.println("SQL script file not found: " + scriptPath);
                return;
            }
            
            // Read the script content
            StringBuilder scriptContent = new StringBuilder();
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) != -1) {
                scriptContent.append(new String(buffer, 0, length));
            }
            
            // Split and execute SQL statements
            String[] statements = scriptContent.toString().split(";");
            for (String statement : statements) {
                if (!statement.trim().isEmpty()) {
                    stmt.execute(statement.trim());
                }
            }
            
            System.out.println("SQL script executed successfully: " + scriptPath);
            
        } catch (SQLException | IOException e) {
            System.err.println("Error executing SQL script: " + scriptPath);
            e.printStackTrace();
        }
    }
}