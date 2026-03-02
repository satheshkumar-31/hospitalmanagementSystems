package com.hospital.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/hospital_db?useSSL=false&serverTimezone=UTC";

    private static final String USER = "root";     
    private static final String PASSWORD = "Sathesh@31";

    public static Connection getConnection() {

        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database Connected!");
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }
    public static void main(String[] args) {
        getConnection();
    }
}
