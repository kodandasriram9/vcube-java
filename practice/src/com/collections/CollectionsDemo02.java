package com.collections;

import java.util.ArrayList;

public class CollectionsDemo02 {
	public static void main(String[] args) {
		ArrayList<Integer> list01 = new ArrayList<>();
		list01.add(10);
		list01.add(15);
		list01.add(20);
		list01.add(25);
		list01.add(30);
		list01.add(35);
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;
		for (int num : list01) {
			if (num > max) {
				max = num;
			}
			if (num < min) {
				min = num;
			}
		}
		System.out.println("Max in ArrayList :" + max);
		System.out.println("Min in ArrayList :" + min);
	}

}
