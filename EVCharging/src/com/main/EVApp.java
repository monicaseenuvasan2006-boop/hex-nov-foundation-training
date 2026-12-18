package com.main;

import com.controller.AuthController;

import java.util.Scanner;

public class EVApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AuthController authController = new AuthController();

        while (true) {
            authController.displayMenu();

            int input;
            try {
                input = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please type a number");
                continue;
            }

            if (input == 0) {
                System.out.println("Bye");
                break;
            }

            switch (input) {
                case 1 -> authController.login();
                case 2 -> authController.signUp();
                default -> System.out.println("Invalid input, try again");
            }
        }
    }
}
