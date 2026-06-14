package com.selfpractic;

public class MatrixOperation {

	public static void main(String[] args) {
		int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		int n = arr.length;
		int diag[]=new int[n];
		for (int i = 0; i < n; i++) {
			diag[i]=arr[i][i];
		}
        
			// Step 1: Reverse even index rows
		for (int i = 0; i < n; i++) {
			if (i % 2 == 0) {
				for (int j = 0; j < arr[i].length / 2; j++) {
					int temp = arr[i][j];
					arr[i][j] = arr[i][arr[i].length - 1 - j];
					arr[i][arr[i].length - 1 - j] = temp;
				}
			}
			// Step 2: Double odd index rows
			else {
				for (int j = 0; j < arr[i].length; j++) {
					arr[i][j] = arr[i][j] * 2;
				}
			}
		}

		// Step 3: Square diagonal elements

		for (int i = 0; i < n; i++) {
			if(i ==1) {
				arr[i][i] = diag[i]*diag[i];
			} else {
			arr[i][i] = arr[i][i] * arr[i][i];
		}
		}

		// Print result
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}

}