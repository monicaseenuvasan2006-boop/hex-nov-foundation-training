package com.controller;

import java.util.Scanner;

public class OperatorController {

    Scanner sc = new Scanner(System.in);

    public void displayMenu() {
        System.out.println("----------OPERATOR DASHBOARD------------");
        System.out.println("1 to Manage Stations");
        System.out.println("2 to Manage Chargers");
        System.out.println("3 to View Station Utilisation");
        System.out.println("0 to Logout");
        System.out.println("----------------------------------------");
    }

    public void dashboard(long operatorId, String username) {
        System.out.println("Operator dashboard for " + username + " (id " + operatorId + ")");

        while (true) {
            displayMenu();

            int input;
            try {
                input = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please type a number");
                continue;
            }

            if (input == 0) {
                System.out.println("Logged out");
                break;
            }

            switch (input) {
                case 1, 2, 3 -> System.out.println("Coming soon");
                default -> System.out.println("Invalid input, try again");
            }
        }
    }
}
