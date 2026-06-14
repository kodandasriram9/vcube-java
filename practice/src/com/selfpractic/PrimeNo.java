package com.selfpractic;

import java.util.Scanner;

public class PrimeNo {

	public static void main(String[] args) {

		// n=8 8 is not prime
		// n=11 11 is prime
		// prime - 11-1,11

//		5 - 1,2,3,4,5
		// 10-1,2,3,4,5,6,7,8,9,10
		// %-reminder 2)10(5
//		               10
		// 0
		// 1)10(10
		// 10
		// 0
//		if(n%2==0) {
//			System.out.println("even");
//		}
//		else if(n%2==1) {
//			System.out.println("odd");
//		}
//		//is n is divisiblye by 400 or not
//		//
//		if(n%400==0) {
//			System.out.println("it is divisible by 400");
//		}
		while (true) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter number : ");

			int n = sc.nextInt();// 10
			int numberOfDivsiors = 0;// 4
			for (int i = 1; i <= n; i++) {
//				System.out.println(i);
				if (n % i == 0) {
//					System.out.println("Checkin"+i);
					numberOfDivsiors = numberOfDivsiors + 1;
				}
			}
			if (numberOfDivsiors == 2) {
				System.out.println("prime ");
			} else {
				System.out.println("not prime");
			}

		}
//		for (int i = 1; i <= n; i++) {
//			int count = 0;
//
//			for (int j = 1; j <= i; j++) {
//				if (i % j == 0) {
//					count++;
//				}
//			}
//
//			if (count == 2) {
//				System.out.print(i + " ");
//			}
//		}

	}
}
