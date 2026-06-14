package com.selfpractic;

public class Sortedarray {

	public static void main(String[] args) {
		System.out.println("MAin Method started ");

		int[] arr = { 40, 30, 25, 15, 5, 2 };
		int temp = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length - 1 - i; j++) {
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}

		}
		System.out.println("After sorting");
		for (int n : arr) {
			System.out.print(n + " ");
		}
	}

}
