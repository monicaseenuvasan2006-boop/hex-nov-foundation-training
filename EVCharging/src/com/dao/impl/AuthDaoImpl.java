package com.dao.impl;

import com.dao.AuthDao;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.model.Driver;
import com.model.Operator;
import com.repository.AuthRepository;

import java.sql.SQLException;

public class AuthDaoImpl implements AuthDao {

    AuthRepository authRepository = new AuthRepository();

    @Override
    public Role login(String username, String password) throws InvalidCredentialsException {
        return authRepository.login(username, password);
    }

    @Override
    public boolean signUp(Driver driver) {
        try {
            authRepository.signUp(driver);
            return true;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("This username, email or license number is already registered");
            } else {
                System.out.println("Problem in signing up, contact admin");
            }
            return false;
        }
    }

    @Override
    public boolean signUp(Operator operator) {
        try {
            authRepository.signUp(operator);
            return true;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("This username or email is already registered");
            } else {
                System.out.println("Problem in signing up, contact admin");
            }
            return false;
        }
    }

    @Override
    public long getUserId(String username) {
        return authRepository.getUserId(username);
    }
}
