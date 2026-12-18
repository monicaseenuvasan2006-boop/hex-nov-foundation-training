package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection dbConnect() {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ev_charging",
                    "root",
                    "root");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL driver jar is missing: " + e.getMessage());
        } catch (SQLException e) {
            throw new RuntimeException("Cannot connect to the database: " + e.getMessage());
        }
    }
}