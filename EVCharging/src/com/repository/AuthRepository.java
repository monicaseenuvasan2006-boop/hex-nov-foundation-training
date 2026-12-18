package com.repository;

import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.model.Driver;
import com.model.Operator;
import com.model.User;
import com.utility.DBConnection;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class AuthRepository {

    public Role login(String username, String password) {

        try (Connection con = DBConnection.dbConnect()) {

            CallableStatement cs = con.prepareCall("{CALL sp_login(?,?,?)}");
            cs.setString(1, username);
            cs.setString(2, password);
            cs.registerOutParameter(3, Types.VARCHAR);

            cs.execute();

            String role = cs.getString(3);   // DRIVER or OPERATOR
            return Role.valueOf(role);

        } catch (SQLException e) {
            if ("45000".equals(e.getSQLState())) {
                throw new InvalidCredentialsException("Invalid credentials");
            }
            throw new RuntimeException("Database problem: " + e.getMessage());
        }
    }

    public void signUp(Driver driver) throws SQLException {

        try (Connection con = DBConnection.dbConnect()) {

            try {
                con.setAutoCommit(false);


                String sql = "INSERT INTO users(username, name, email, phone, password_hash, role) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement pstmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
                User user = driver.getUser();
                pstmt.setString(1, user.getUsername());
                pstmt.setString(2, user.getName());
                pstmt.setString(3, user.getEmail());
                pstmt.setString(4, user.getPhone());
                pstmt.setString(5, user.getPassword());
                pstmt.setString(6, user.getRole().toString());
                pstmt.executeUpdate();

                ResultSet rst = pstmt.getGeneratedKeys();
                rst.next();
                long userId = rst.getLong(1);
                user.setUserId(userId);


                sql = "INSERT INTO driver(driver_id, license_no, wallet_balance) VALUES (?, ?, ?)";
                pstmt = con.prepareStatement(sql);
                pstmt.setLong(1, userId);
                pstmt.setString(2, driver.getLicenseNo());
                pstmt.setDouble(3, driver.getWalletBalance());
                pstmt.executeUpdate();


                con.commit();

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    public void signUp(Operator operator) throws SQLException {

        try (Connection con = DBConnection.dbConnect()) {

            try {
                con.setAutoCommit(false);

                String sql = "INSERT INTO users(username, name, email, phone, password_hash, role) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement pstmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
                User user = operator.getUser();
                pstmt.setString(1, user.getUsername());
                pstmt.setString(2, user.getName());
                pstmt.setString(3, user.getEmail());
                pstmt.setString(4, user.getPhone());
                pstmt.setString(5, user.getPassword());
                pstmt.setString(6, user.getRole().toString());
                pstmt.executeUpdate();

                ResultSet rst = pstmt.getGeneratedKeys();
                rst.next();
                long userId = rst.getLong(1);
                user.setUserId(userId);

                sql = "INSERT INTO operator(operator_id, company_name) VALUES (?, ?)";
                pstmt = con.prepareStatement(sql);
                pstmt.setLong(1, userId);
                pstmt.setString(2, operator.getCompanyName());
                pstmt.executeUpdate();

                con.commit();

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // returns the user_id for a username, or -1 if not found (same idea as getLearnerId in LMS)
    public long getUserId(String username) {

        String sql = "SELECT user_id FROM users WHERE username = ?";

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rst = pstmt.executeQuery();
            if (rst.next()) {
                return rst.getLong("user_id");
            }
            return -1;

        } catch (SQLException e) {
            throw new RuntimeException("Database problem: " + e.getMessage());
        }
    }
}
