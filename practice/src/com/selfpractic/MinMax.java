package com.selfpractic;

public class MinMax {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		int[] arr = { 10, 25, 5, 40, 15 };
		int min = arr[0];
		int max = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
			}
			if (arr[i] > max) {
				max = arr[i];
			}

		}
		System.out.println("Maxmum Number is :" + max);
		System.out.println("Minimum Number is :" + min);

	}

}
