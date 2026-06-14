package com.selfpractic;

import java.util.Scanner;

public class CheckBlance {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int balance = 2500;
		try {
			System.out.println("Enter the amount ypu want to Withdraw");
			int amount = sc.nextInt();
			if (amount < balance) {
				System.out.println("Withdraw done Succesfully");
			} else {
				throw new InsufficientBalance();
			}
		} catch (InsufficientBalance e) {
			System.err.println(e);
		}
		sc.close();
	}

}
