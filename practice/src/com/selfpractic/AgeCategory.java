package com.selfpractic;

import java.util.Scanner;

//Write a Java program to check whether a given Age Category
public class AgeCategory {

	public static void main(String[] args) {
		System.out.println("Age Category");

		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();

		if (age > 0 && age <= 5) {

			System.out.println("Your Are a Child ");
		} else if (age >= 6 && age <= 12) {
			System.out.println("Your are a Kid ");
		} else if (age >= 13 && age <= 19) {
			System.out.println("Your are a Teenager ");
		} else if (age >= 20 && age <= 35) {
			System.out.println("Your are a Young ");
		} else if (age >= 36 && age <= 59) {
			System.out.println("Your are a Middle age ");
		} else if (age >= 60 && age <= 120) {
			System.out.println("Your are a Old age");
		} else {
			System.out.println("Invalid Age");
		}
		sc.close();

	}

}
