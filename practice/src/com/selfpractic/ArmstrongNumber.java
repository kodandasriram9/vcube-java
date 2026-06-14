package com.selfpractic;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		int n = sc.nextInt();
		String s = Integer.toString(n);
		int count = s.length();
		int r = 0;
		int temp = n;
		int n1 = 0;
		while (temp != 0) {
			r = temp % 10;
			n1 = n1 + (int) (Math.pow(r, count));
			temp = temp / 10;

		}
		if (n1 == n) {
			System.out.println("Given number is Amstrong number");
		} else {
			System.out.println("Given number is not Amstrong number");
		}
		sc.close();
	}

}
