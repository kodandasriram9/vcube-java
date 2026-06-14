package com.selfpractic;

import java.util.Scanner;

public class Sumof2DArr {

	public static void main(String[] args) {
		System.out.println("Enter one by one values");
		Scanner sc = new Scanner(System.in);
		int[][] arr = new int[2][2];
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {

				arr[i][j] = sc.nextInt();
				sum = sum + arr[i][j];
			}
		}
		System.out.println("Sum: " + sum);
		sc.close();
	}

}
