package com.fundamentals;

public class DataTypes {

	public static void main(String[] args) {
//--------Primitive data types---------

		byte b = 127;
		short s = 30000;
		int i = 1000000000;
		long l = 1000000000000l;

		float f = 3.14f;
		double d = 3.1415342;

		char c = 'A';
		boolean flag = true;

//---------Non Primitive data type--------

		String str = "Hello java";
		int[] arr = { 1, 2, 3, 4, 5 };

//--------Printing the output----------
		System.out.println(b);
		System.out.println(s);
		System.out.println(i);
		System.out.println(l);
		System.out.println(f);
		System.out.println(d);
		System.out.println(c);
		System.out.println(flag);
		System.out.println(str);
		System.out.print("Array : ");
		for (int num : arr) {
			System.out.print(num + " ");
		}
		System.out.println();

	}

}
