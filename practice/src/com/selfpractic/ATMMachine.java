package com.selfpractic;

import java.util.Scanner;

public class ATMMachine {

	public static void main(String[] args) {

		System.out.println("Enter Your PIN ");
		Scanner sc = new Scanner(System.in);
		int pin = sc.nextInt();

		int balance = 20000;
		int atmCash = 50000;

		if (pin >= 1000 && pin <= 9999) {
			String yn = "";

			do {
				System.out.println("\n****** ATM MENU ******");
				System.out.println("1. Check Balance");
				System.out.println("2. Withdraw");
				System.out.println("3. Deposit");

				int choice = sc.nextInt();

				switch (choice) {

				case 1 -> System.out.println("Your Balance: " + balance);

				case 2 -> {
					System.out.println("Enter amount to withdraw:");
					int withdraw = sc.nextInt();

					if (withdraw <= balance) {

						if (withdraw <= atmCash) {
							balance -= withdraw;
							atmCash = atmCash - withdraw;

							System.out.println("Please collect your cash ");
							System.out.println("Remaining Balance: " + balance);
						} else {
							System.out.println("Sorry! No Cash in ATM ");
						}

					} else {
						System.out.println("Insufficient Balance ");
					}
				}

				case 3 -> {
					System.out.println("Enter amount to deposit:");
					int deposit = sc.nextInt();

					balance = balance + deposit;
					atmCash = atmCash + deposit;

					System.out.println("Amount Deposited ");
					System.out.println("Updated Balance: " + balance);
				}

				default -> System.out.println("Invalid Option ");
				}

				System.out.println("\nDo you want to continue? (y/n)");
				yn = sc.next();

			} while (yn.equalsIgnoreCase("y"));

		} else {
			System.out.println("Your PIN is Invalied");
		}

		sc.close();
	}

}
