package com.dao;

import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.model.Driver;
import com.model.Operator;

public interface AuthDao {
    Role login(String username, String password) throws InvalidCredentialsException;
    boolean signUp(Driver driver);
    boolean signUp(Operator operator);
    long getUserId(String username);
}
