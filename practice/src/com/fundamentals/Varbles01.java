package com.fundamentals;

public class Varbles01 {

	// Instance Variable Declaration we can declare in class and if we want to
	// access we create the object
	int ia = 10;
	int ib = 20;
	// Static variable Declaration we can declaration in anywhere in class but we
	// can access in the method without creating a object
	static int sa = 30;
	static String sb = "Sriram";

	public static void main(String[] args) {
		// Local variable Declaration
		int la = 40;
		int lb = 50;
		Varbles01 a = new Varbles01();

		// instance variable Calling or Printing
		System.out.println("Instance Variable : " + a.ia);
		System.out.println("Instance Variable : " + a.ib);

		// Local variable Calling or Printing
		System.out.println("Local Variable : " + la);
		System.out.println("local Variable : " + lb);

		// Static variable Calling or Printing
		System.out.println("Ststic Variable : " + sa);
		System.out.println("Static Variable : " + sb);

	}

}
