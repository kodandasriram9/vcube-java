package com.collections;

import java.util.ArrayList;

public class CollectionsDemo1 {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(15);
		list.add(20);
		list.add(25);
		list.add(30);
		list.add(35);
		int evenCount = 0;
		int oddCount = 0;
		for (int num : list) {
			if (num % 2 == 0) {
				evenCount++;
			} else {
				oddCount++;
			}
		}
		System.out.println("Even Count :" + evenCount);
		System.out.println("Odd Count :" + oddCount);
	}

}
