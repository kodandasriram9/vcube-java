package com.fundamentals;

//Create a method with No Argument With Return Type
public class Methods2 {

	int studentMakes() {
		return 35;
	}

	public static void main(String[] args) {

		Methods2 sm = new Methods2();
		int num=sm.studentMakes();
		System.out.println("Student marks :" + num);
	}

}
