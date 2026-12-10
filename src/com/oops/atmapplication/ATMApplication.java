
package com.oops.atmapplication;

import java.util.Scanner;

public class ATMApplication implements ATMOperations {

    Scanner sc = new Scanner(System.in);

    ATM b1 = new ATM(1234598762, "Vennela", 5000, 8110);
    ATM b2 = new ATM(1465874520, "Laharika", 10000, 2560);
    ATM b3 = new ATM(1674598762, "Rasagna", 3000, 7810);
    ATM b4 = new ATM(1298998762, "Abhigna", 8000, 3210);

    ATM[] arr = {b1, b2, b3, b4};

    ATM account = null;

//  Starting point of ATM application
    public void start() {

        int attempts = 0;

        while (attempts < 3 && account == null) {

            System.out.println("Enter your PIN:");
            long pin = sc.nextLong();

            if (pin < 1000 || pin > 9999) {
                attempts++;
                System.out.println("PIN must contain exactly 4 digits.");
            }
            else {
                for (ATM b : arr) {
                    if (pin == b.getPin()) {
                        account = b;
                        break;
                    }
                }

                if (account == null) {
                    attempts++;
                    System.out.println("Incorrect PIN.");
                }
            }

            if (account == null) {
                System.out.println("Remaining attempts: " + (3 - attempts));
            }
        }

        if (account != null) {
            System.out.println("Welcome " + account.getAccountHolderName());
            menu();
        }
        else {
            System.out.println("Maximum attempts reached!");
            System.out.println("ATM access blocked.");
        }
    }

    public void menu() {

        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Change PIN");
            System.out.println("5. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            switch (choice) {

                case 1 -> deposit();

                case 2 -> withDraw();

                case 3 -> checkBalance();

                case 4 -> changePin();

                case 5 -> System.out.println("Thank you for using ATM!");

                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }

    @Override
    public void deposit() {

        System.out.println("Enter amount to deposit:");
        double amount = sc.nextDouble();

        if (amount > 0) {
            account.setBalance(account.getBalance() + amount);

            System.out.println("Deposit Successful!");
            checkBalance();
        }
        else {
            System.out.println("Enter a valid amount.");
        }
    }

    @Override
    public void withDraw() {

        System.out.println("Enter amount to withdraw:");
        double amount = sc.nextDouble();

        if (amount > 0 && amount <= account.getBalance()) {

            account.setBalance(account.getBalance() - amount);

            System.out.println("Withdrawal Successful!");
            checkBalance();
        }
        else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    @Override
    public void checkBalance() {

        System.out.println("Available Balance: " + account.getBalance());
    }

    @Override
    public void changePin() {

        System.out.println("Enter new PIN:");
        long pin = sc.nextLong();

        if (pin >= 1000 && pin <= 9999) {

            account.setPin(pin);

            System.out.println("PIN Changed Successfully!");
        }
        else {
            System.out.println("Invalid PIN! PIN must contain 4 digits.");
        }
    }
}
