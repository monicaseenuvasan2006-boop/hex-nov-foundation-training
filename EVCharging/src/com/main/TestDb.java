package com.main;

import com.utility.DBConnection;
import java.sql.Connection;

public class TestDb {
    public static void main(String[] args) {
        Connection con = DBConnection.dbConnect();
        if (con != null) {
            System.out.println("Connected to ev_charging");
        } else {
            System.out.println("Not connected, check the message above");
        }
    }
}
