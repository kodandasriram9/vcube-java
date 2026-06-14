package com.selfpractic;

public class DuplicateValues {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 3, 2, 1, 4 };
		int n = arr.length;
		System.out.println("Unique Elements: ");
		for (int i = 0; i < n; i++) {
			boolean isDuplicate = false;
			for (int j = 0; j < i; j++) {
				if (arr[i] == arr[j]) {
					isDuplicate = true;
					break;
				}
			}
			if (!isDuplicate) {
				System.out.print(arr[i] + "");
			}
		}
	}
}
