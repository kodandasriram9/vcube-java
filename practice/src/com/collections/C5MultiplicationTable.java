package com.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class C5MultiplicationTable {
	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println();
		List<Integer> numbers = new ArrayList<>();
		numbers.add(sc.nextInt() );

		List<Integer> multipliers = new ArrayList<>();

		for (int i = 1; i <= 10; i++) {
			multipliers.add(i);  
		}

		for (Integer num : numbers) {
			System.out.println("Table of " + num);

			for (Integer m : multipliers) {
				System.out.println(num + " x " + m + " = " + (num * m));
			}
		}
	}
}