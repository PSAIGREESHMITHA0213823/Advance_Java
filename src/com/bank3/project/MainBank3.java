package com.bank3.project;

import java.util.Scanner;

public class MainBank3 {

    public static void main(String[] args) {

        BankController bankcontroller = new BankController();
        Scanner sc = new Scanner(System.in);

        int roleChoice = name(sc); // store choice once

        if (roleChoice == 1) { // User
            String username = username(sc);
            long accountId = accountId(sc);
            userChoice(bankcontroller, sc, username, accountId);

        } else if (roleChoice == 2) { // Admin
            adminChoice(bankcontroller, sc);
        } else {
            System.out.println("You have entered wrong number, please try again.");
        }
    }

   
    // User choice
    private static void userChoice(BankController bankcontroller, Scanner sc, String username, long accountId) {
        int choice;
        do {
            System.out.println("1. Show Account\n2. Deposit\n3. Withdraw\n4. Exit");
            System.out.print("Enter The Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bankcontroller.showAccount(accountId); // directly use logged in accountId
                    break;

                case 2:
                    System.out.print("Enter the deposit amount: ");
                    double depositAmount = sc.nextDouble();
                    bankcontroller.deposit(accountId, depositAmount);
                    break;

                case 3:
                    System.out.print("Enter the withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();
                    bankcontroller.withdraw(accountId, withdrawAmount);
                    break;

                case 4:
                    System.out.println("App is exited");
                    break;

                default:
                    System.out.println("Invalid Number, Please Try Again.");
            }
        } while (choice != 4);
    }

    // Admin choice
    private static void adminChoice(BankController bankcontroller, Scanner sc) {
        int choice;
        do {
            System.out.println("1. Create Account\n2. View Account\n3. Show All Accounts\n4. Delete Account\n5. Exit");
            System.out.print("Enter The Choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    createAccount(bankcontroller, sc);
                    break;

                case 2:
                    showAccount(bankcontroller, sc);
                    break;

                case 3:
                    bankcontroller.printAllAccounts();
                    break;

                case 4:
                    deleteAccount(bankcontroller, sc);
                    break;

                case 5:
                    System.out.println("App is exited");
                    break;

                default:
                    System.out.println("Invalid Number, Please Try Again.");
            }
        } while (choice != 5);
    }
    
    
    // Check User or Admin
    private static int name(Scanner sc) {
        System.out.println("Enter 1 if you are User\nEnter 2 if you are Admin");
        int name = sc.nextInt();
        sc.nextLine(); // consume newline
        return name;
    }


    // Create account
    private static void createAccount(BankController bankcontroller, Scanner sc) {
        long id = accountId(sc); // use validated method
        String username = username(sc); // use validated method

        System.out.print("Enter initial deposit: ");
        double deposit = sc.nextDouble();
        sc.nextLine();

        bankcontroller.createAccount(id, username, deposit);
    }

    // Delete account
    private static void deleteAccount(BankController bankcontroller, Scanner sc) {
        long id = accountId(sc);
        bankcontroller.deleteAccount(id);
    }

    // Show account
    private static void showAccount(BankController bankcontroller, Scanner sc) {
        long id = accountId(sc);
        bankcontroller.showAccount(id);
    }

    // Username validation
    private static String username(Scanner sc) {
        String username;
        while (true) {
            System.out.println("Enter Username (letters only):");
            username = sc.nextLine();
            if (username.matches("[a-zA-Z]+")) {
                return username;
            } else {
                System.out.println("Invalid username! Please use letters only.");
            }
        }
    }

    // Account ID validation
    private static long accountId(Scanner sc) {
        long accountId;
        while (true) {
            System.out.println("Enter AccountId (positive number):");
            if (sc.hasNextLong()) {
                accountId = sc.nextLong();
                sc.nextLine(); // consume newline
                if (accountId > 0) {
                    return accountId;
                } else {
                    System.out.println("Account ID must be greater than zero.");
                }
            } else {
                System.out.println("Invalid input! Please enter a numeric Account ID.");
                sc.nextLine(); // clear invalid input
            }
        }
    }
}
