package com.selfpractic;

public class SumofEven {

	public static void main(String[] args) {
		int Sum = 0;
		int odd = 0;
		int CountEven = 0;
		int CountOdd = 0;
		for (int i = 1; i <= 50; i++) {
			if (i % 2 == 0) {
				CountEven++;
				System.out.println(i + " ");
				Sum += i;

			} else {
				CountOdd++;
				odd += i;

			}

		}
		System.out.println("Sum of all even Numbers :" + Sum);
		System.out.println("Sum of all Odd Numbers :" + odd);
		System.out.println("Count of Even :" + CountEven);
		System.out.println("Count of odd :" + CountOdd);

	}

}
