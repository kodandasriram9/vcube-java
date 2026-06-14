package com.selfpractic;

import java.util.Scanner;

public class ArrayDivision {

	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 50 };
		Scanner sc = new Scanner(System.in);
		try {
			System.out.print("Enter Array index:");
			int index = sc.nextInt();

			System.out.print("Enter number to divide:");
			int num = sc.nextInt();
			int result = arr[index] / num;

			System.out.println("Result:" + result);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array Index Out Of Bounds Exception");
		} catch (ArithmeticException e) {
			System.out.println("Diviide by zero");
		}

		sc.close();
	}

}
