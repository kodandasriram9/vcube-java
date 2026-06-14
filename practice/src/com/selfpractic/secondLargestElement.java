package com.selfpractic;

public class secondLargestElement {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		int[] arr = { 10, 25, 40, 15, 30 };
		int max = arr[0];
		int secondMax = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > max) {
				secondMax = max;
				max = arr[i];
			} else if (arr[i] > secondMax && arr[i] != max) {
				secondMax = arr[i];
			}

		}

		System.out.println("Second largest Number is :" + secondMax);

	}

}
