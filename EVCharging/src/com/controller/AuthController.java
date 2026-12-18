package com.controller;

import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.model.Driver;
import com.model.Operator;
import com.model.User;

import java.util.Scanner;

public class AuthController {

    AuthDao authDao = new AuthDaoImpl();
    Scanner sc = new Scanner(System.in);
    DriverController driverController = new DriverController();
    OperatorController operatorController = new OperatorController();

    public void displayMenu() {
        System.out.println("----------EV CHARGING------------");
        System.out.println("1 to Login");
        System.out.println("2 to Sign up");
        System.out.println("0 to Exit");
        System.out.println("---------------------------------");
    }

    public void login() {
        System.out.println("Username:");
        String username = sc.nextLine();
        System.out.println("Password:");
        String password = sc.nextLine();

        try {
            Role role = authDao.login(username, password);
            System.out.println("Welcome " + username + " (" + role + ")");

            long userId = authDao.getUserId(username);

            switch (role) {
                case DRIVER -> driverController.dashboard(userId, username);
                case OPERATOR -> operatorController.dashboard(userId, username);
            }

        } catch (InvalidCredentialsException e) {
            System.out.println(e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }
    }

    public void signUp() {
        System.out.println("Enter name: ");
        String name = sc.nextLine();
        System.out.println("Enter username: ");
        String username = sc.nextLine();
        System.out.println("Enter email: ");
        String email = sc.nextLine();
        System.out.println("Enter password: ");
        String password = sc.nextLine();
        System.out.println("Enter phone: ");
        String phone = sc.nextLine();
        System.out.println("Sign up as (1 for Driver, 2 for Operator): ");
        String choice = sc.nextLine().trim();

        // simple checks before we touch the database
        if (name.isBlank() || username.isBlank() || email.isBlank() || password.isBlank()) {
            System.out.println("Name, username, email and password are required");
            return;
        }
        if (!email.contains("@")) {
            System.out.println("Please enter a valid email");
            return;
        }

        switch (choice) {
            case "1" -> {
                System.out.println("Enter driving license number: ");
                String licenseNo = sc.nextLine();
                if (licenseNo.isBlank()) {
                    System.out.println("License number is required");
                    return;
                }
                User user = new User(username, name, email, phone, password, Role.DRIVER);
                Driver driver = new Driver(user, licenseNo, 0);   // new driver starts with wallet 0
                if (authDao.signUp(driver)) {
                    System.out.println("Sign up success, please login");
                }
            }
            case "2" -> {
                System.out.println("Enter company name: ");
                String companyName = sc.nextLine();
                if (companyName.isBlank()) {
                    System.out.println("Company name is required");
                    return;
                }
                User user = new User(username, name, email, phone, password, Role.OPERATOR);
                Operator operator = new Operator(user, companyName);
                if (authDao.signUp(operator)) {
                    System.out.println("Sign up success, please login");
                }
            }
            default -> System.out.println("Invalid choice, please type 1 or 2");
        }
    }
}
