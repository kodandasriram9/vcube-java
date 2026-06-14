package com.selfpractic;

public class DiagonalSum {

	public static void main(String[] args) {
		int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		int n = arr.length;
		int sum1 = 0;
		int sum2 = 0; 

		for (int i = 0; i < n; i++) {
			sum1 += arr[i][i];
			sum2 += arr[i][n - 1 - i];
		}
		System.out.println("Primary Diagonal Sum = " + sum1);
		System.out.println("Scondary Diagonal Sum = " + sum2);
	}

}
