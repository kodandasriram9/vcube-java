package com.selfpractic;

import java.util.Scanner;

public class LogicalStatements {

	public static void main(String[] args) {

		System.out.println("main Method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Marks Percentage :");

		double marksP = sc.nextDouble();

		if (marksP > 100 || marksP < 0) {
			System.out.println("Invalid marks Percentage !!");
		} else if (marksP >= 90) {
			System.out.println("Your Grade is A");
		} else if (marksP >= 80) {
			System.out.println("Your Grade is B");
		} else if (marksP >= 70) {
			System.out.println("Your Grade is C ");
		} else if (marksP >= 60) {
			System.out.println("Your Grade is D ");
		} else if (marksP >= 35) {
			System.out.println("You Just passed");
		} else {
			System.out.println("ohh Your failed better luck next time ");
		}
		sc.close();
	}

}
