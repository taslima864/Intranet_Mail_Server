package com.sumaya;
import java.sql.*;

public class ConProvider {

    public static Connection getConnection() {
        Connection con = null;
        String url = "jdbc:mysql://localhost:3306/intranet_mail"; // Your MySQL DB name
        String user = "root"; // MySQL username
        String pass = "123456"; // MySQL password

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Get connection
            con = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Database Connection Failed: " + e);
        }
        return con;
    }
}
