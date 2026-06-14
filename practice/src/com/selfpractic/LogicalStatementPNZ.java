package com.selfpractic;

import java.util.Scanner;

public class LogicalStatementPNZ {
	public static void main(String[] args) {
		System.out.println("Main Mathod Started");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();

		if (num > 0) {
			System.out.println(num + " : Number id POsitiv");
		} else if (num < 0) {
			System.out.println(num + " : Number is Negative");
		} else {
			System.out.println(num + " : Number is equle to Zero");
		}
sc.close();
	}
}
