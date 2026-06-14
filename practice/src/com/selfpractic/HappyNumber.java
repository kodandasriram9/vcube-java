package com.selfpractic;

public class HappyNumber {

	public static void main(String[] args) {

		System.out.println("Enter Number : ");

		int a = 19;
		int sum = 0;
		int r = 0;

		while (a != 0) {
			r = a % 10;
			r = r * r;
			a = a / 10;
			sum += r;

		}
		if (sum == 1) {
			System.out.println("Number is HappyNumber ");
		} else {
			System.out.println("Number is Not HappyNumber ");
		}

	}

}
