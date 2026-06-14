package com.selfpractic;

import java.util.Scanner;

public class LogicalStatementsL2N {

	public static void main(String[] args) {
		System.out.println("Main Method Started");

		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();

		if (a > b && a > c) {
			System.out.println(a + " is Largest Number");
		} else if (b > a && b > c) {
			System.out.println(b + " is Largest Number ");

		} else {
			System.out.println(c + " is Largest Number");
		}
		sc.close();
	}

}
