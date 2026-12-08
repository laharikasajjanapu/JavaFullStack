
package com.oops.atmapplication;

import java.util.Scanner;

public class ATMApplication {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        ATM b1 = new ATM(1234598762, "Vennela", 5000, 8110);
        ATM b2 = new ATM(1465874520, "Laharika", 10000, 2560);
        ATM b3 = new ATM(1674598762, "Rasagna", 3000, 7810);
        ATM b4 = new ATM(1298998762, "Abhigna", 8000, 3210);

        ATM[] arr = {b1, b2, b3, b4};

        int attempts = 0;
        ATM account = null;

        while (attempts < 3 && account == null) {

            System.out.println("Enter the PIN:");
            long pin = sc.nextLong();

            if (pin < 1000 || pin > 9999) {

                attempts++;
                System.out.println("PIN must contain exactly 4 digits");

            } else {

                for (ATM b : arr) {

                    if (pin == b.getPin()) {

                        account = b;
                        break;
                    }
                }

                if (account == null) {

                    attempts++;
                    System.out.println("Incorrect PIN");

                }
            }

            if (account == null) {
                System.out.println("Remaining attempts: " + (3 - attempts));
            }
        }

        if (account != null) {

            System.out.println("Welcome " + account.getAccountHolderName());

            int n;

            do {

                System.out.println("\n1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Change PIN");
                System.out.println("5. Exit");

                System.out.println("Enter your choice:");
                n = sc.nextInt();

                switch (n) {

                case 1 -> {
                    deposit(account);
                }

                case 2 -> {
                    withDraw(account);
                }

                case 3 -> {
                    checkBalance(account);
                }

                case 4 -> {
                    changePin(account);
                }

                case 5 -> {
                    System.out.println("Thank you for using ATM");
                }

                default -> {
                    System.out.println("Invalid choice");
                }

                }

            } while (n != 5);

        } else {

            System.out.println("Maximum attempts reached!");
            System.out.println("ATM access blocked.");

        }

    }

    public static void deposit(ATM b) {

        System.out.println("Enter the amount to deposit:");
        double amount = sc.nextDouble();

        if (amount > 0) {

            double newBalance = b.getBalance() + amount;
            b.setBalance(newBalance);

            System.out.println("Deposit Successful");
            checkBalance(b);

        } else {

            System.out.println("Enter a valid amount");
        }
    }

    public static void withDraw(ATM b) {

        System.out.println("Enter the amount to withdraw:");
        double amount = sc.nextDouble();

        if (amount > 0 && amount <= b.getBalance()) {

            double newBalance = b.getBalance() - amount;
            b.setBalance(newBalance);

            System.out.println("Withdraw Successful");
            checkBalance(b);

        } else {

            System.out.println("Insufficient balance or invalid amount");
        }
    }

    public static void checkBalance(ATM b) {

        System.out.println("Available Balance: " + b.getBalance());
    }

    public static void changePin(ATM b) {

        System.out.println("Enter new PIN:");
        long pin = sc.nextLong();

        if (pin >= 1000 && pin <= 9999) {

            b.setPin(pin);
            System.out.println("PIN Changed Successfully");

        } else {

            System.out.println("Invalid PIN! PIN must contain 4 digits");
        }
    }

}
