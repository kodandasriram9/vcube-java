package com.collections;

//1. Write a Java program to find all pairs of numbers in a list whose sum equals a given target value.
//Input:List = [2, 7, 11, 15, 3, 6]
//Target = 9
//Output:(2, 7),(3, 6)
import java.util.ArrayList;

public class Pairofsum {
	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<>();

		list.add(2);
		list.add(7);
		list.add(11);
		list.add(15);
		list.add(3);
		list.add(6);

		int target = 9;

		System.out.println("Pairs whose sum is " + target + ":");

		for (int i = 0; i < list.size(); i++) {
			for (int j = i + 1; j < list.size(); j++) {

				if (list.get(i) + list.get(j) == target) {
					System.out.println("(" + list.get(i) + ", " + list.get(j) + ")");
				}
			}
		}
	}
}
