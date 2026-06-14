package com.selfpractic;

import java.util.Scanner;

public class TestLSDemo {

	public static void main(String[] args) {

		System.out.println("main mathod started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int num = sc.nextInt();

		if (num % 2 == 0) {
			System.out.println("The given number is even !!");
		} else {
			System.out.println("The Given Number is odd !!");
		}

	}
}
