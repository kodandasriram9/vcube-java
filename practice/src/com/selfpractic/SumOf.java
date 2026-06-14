package com.selfpractic;

import java.util.Scanner;

public class SumOf {

	public static void main(String[] args) {
		System.out.println("Enter Number : ");

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int n1 = 0;
		int i;
		for (i = 1; i <= n; i++) {
			n1 += i;

		}
		System.out.println("Sum is" + n1);
		sc.close();
	}
}
