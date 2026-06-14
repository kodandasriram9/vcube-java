package com.fundamentals;
//Create a method with Arguments With Return Type

//Accept marks of 5 subjects.
//Calculate and return total marks.
public class Methods4 {

	int calculateTotal(int sub1, int sub2, int sub3, int sub4, int sub5) {
		int totalMarks = sub1 + sub2 + sub3 + sub4 + sub5;
		return totalMarks;
	}

	public static void main(String[] args) {

		Methods4 s = new Methods4();
		int total = s.calculateTotal(85, 69, 92, 79, 99);
		System.out.println("Total Markes :" + total);

	}

}
