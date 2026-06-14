package com.selfpractic;

import java.util.Scanner;

public class ArrayRatations {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
		System.out.println("Enter How many time you want to Rotate..?");
		int r = sc.nextInt();
		System.out.println("Before Rotation ! ");
		for (int a : arr) {
			System.out.print(a + " ");
		}
		arrayRotation(arr, r);
		System.out.println();
		System.out.println("After Rotation !");
		for (int a : arr) {
			System.out.print(a + " ");
		}
		sc.close();
	}

	public static void arrayRotation(int[] arr, int r) {
		int start = 0;
		int end = arr.length - 1;
		arrRevers(arr, start, end);
		arrRevers(arr, start, r - 1);
		arrRevers(arr, r, end);

	}

	public static void arrRevers(int[] arr, int start, int end) {
		int temp = 0;
		while (start < end) {
			temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
	}

}
