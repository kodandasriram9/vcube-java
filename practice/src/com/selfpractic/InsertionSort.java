package com.selfpractic;

public class InsertionSort {

	public static void main(String[] args) {
		int[] arr = { 4, 3, 2, 1 };
		int temp = 0;
		int j = 0;	
		for (int i = 1; i < arr.length; i++) {
			temp = arr[i];//3
			j = i;//1
			//1>0 && 4>3
			while (j > 0 && arr[j - 1]>temp) {
				arr[j]=arr[j-1];
				j--;
			}

			arr[j] = temp;
		}
		for (int a : arr)
			System.out.print(a + " ");
	}

}
