package com.fundamentals;

import java.util.Scanner;

//Sum of Two Integers
public class DataTypes01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A and B values ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = a + b;
		System.out.println("Sum of a+b:" + c);
		sc.close();
	}

}

class AreaofRectangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Length and Breath values ");
		int l = sc.nextInt();
		int b = sc.nextInt();
		int c = l * b;
		System.out.println("Area of Rectangle:" + c);
		sc.close();
	}
}
