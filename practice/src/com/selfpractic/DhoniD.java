package com.selfpractic;

public class DhoniD {

	public static void main(String[] args) {
		char[] a = { 'S', 'R', 'I', 'R', 'A', 'M' };
		char a1 = 65;

		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				if (i == j || i + j == a.length - 1) {
					System.out.print(a[i] + " ");
				} else {
					System.out.print(a1++ + " ");
				}
			}
			System.out.println();
		}
	}

}
