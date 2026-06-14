package com.collections;

import java.util.ArrayList;

public class CollectionsDemo4 {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(11);
        list.add(13);
        list.add(15);
        list.add(17);
        list.add(20);

        System.out.println("Prime Numbers:");

        for (int num : list) {
            boolean isPrime = true;

            if (num <= 1) {
                isPrime = false;
            } else {
                for (int i = 2; i < num/2; i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
            }
        }
	}

}
