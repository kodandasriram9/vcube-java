package com.atm.functions;

import java.util.Scanner;

class ATM {

    int balance = 1000;

    void checkBalance() {
        System.out.println("Balance: " + balance);
    }

    void deposit(int amount) {
        balance = balance + amount;
        System.out.println(amount + " Deposited");
    }

    void withdraw(int amount) {
        if (amount <= balance) {   // <-- small if still needed for logic
            balance = balance - amount;
            System.out.println(amount + " Withdrawn");
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATM obj = new ATM();

        System.out.println("1.Check Balance");
        System.out.println("2.Deposit");
        System.out.println("3.Withdraw");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                obj.checkBalance();
                break;

            case 2:
                System.out.print("Enter amount: ");
                int d = sc.nextInt();
                obj.deposit(d);
                break;

            case 3:
                System.out.print("Enter amount: ");
                int w = sc.nextInt();
                obj.withdraw(w);
                break;

            default:
                System.out.println("Invalid option");
        }
    }
}