package com.constructors;

public class DefaultContorDemo1 {

	int num;
	String name;

	public static void main(String[] args) {
		System.out.println("Main Method Started ");

// The below object is created with the help of default constructor
// Whenever the class dose not contains any other constructors then java
// Compiler will created default constructor
		DefaultContorDemo1 d1 = new DefaultContorDemo1();
		System.out.println(d1.num);
		System.out.println(d1.name);
		
//the Constructor Scanner() is undefined 
//Scanner sc=new Scanner(System.in) this passing argument (System.in )
		System.out.println("Main Method Ended");
	}
}
