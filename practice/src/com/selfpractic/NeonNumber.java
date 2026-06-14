package com.selfpractic;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		int num = sc.nextInt();
		int squre = num * num;
		int Sum = 0;
		while (squre != 0) {
			int r = squre % 10;
			Sum = Sum + r;
			squre= squre / 10;
		}
		if (Sum == num) {
			System.out.println("num is NEON");
		} else {
			System.out.println("Num is not NEON");
		}
sc.close();
	}

}
