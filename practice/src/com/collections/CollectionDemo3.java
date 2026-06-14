package com.collections;

import java.util.ArrayList;

public class CollectionDemo3 {

	public static void main(String[] args) {
		ArrayList<Integer> l = new ArrayList<>();
		l.add(10);
		l.add(25);
		l.add(40);
		l.add(15);
		l.add(35);
		l.add(20);
		int largest = 0;
		int secondL = largest;

		for (int num : l) {

			if (num > largest) {
				secondL = largest;
				largest = num;
			} else if (num > secondL && num != largest) {
				secondL = num;
			}
		}

		System.out.println("Second Largest Element: " + secondL);

	}

}
