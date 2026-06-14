package com.constructors;

public class Student {

	int sid;
	String sname;
	int age;

	// No-Arg Constructor
	Student() {
		System.out.println("No-arg Constructor called!");
	}

	{
		System.out.println("Instance block called!");
	}

	// Parameterized Constructor
	Student(int sid, String sname, int age) {
		this.age = age;
		this.sid = sid;
		this.sname = sname;
		System.out.println("Parameterized Constructor ");
	}

	public static void main(String[] args) {

		System.out.println("Main Method Started");
		Student s1 = new Student(101, "Sriram", 23);
		s1.show();

		System.out.println("Main Method Started");
		Student s2 = new Student(102, "Manu", 21);
		s2.show();

		System.out.println("Main Method Ended");

	}

	void show() {
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(age);
	}

}
