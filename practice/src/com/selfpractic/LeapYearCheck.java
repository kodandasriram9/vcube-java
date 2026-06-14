package com.selfpractic;

import java.util.Scanner;

//Write a Java program to check whether a given year is a leap year or not. Check your program using the following years: 2100, 1900, 2400
public class LeapYearCheck {

	public static void main(String[] args) {
		System.out.println("Main Method Started");

		Scanner sc = new Scanner(System.in);
		int year = sc.nextInt();

		if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {

			System.out.println("Enter Year is Leap Year ");
		} else {
			System.out.println("Enter is not Lape Year ");
		}
sc.close();
	}

}
