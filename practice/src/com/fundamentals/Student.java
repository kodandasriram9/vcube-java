package com.fundamentals;

public class Student {

	String name;
	int id;
	char gender;

	int maths;
	int english;
	int hindi;
	int social;
	int science;

	int calculateSum() {
		return maths + english + hindi + social + science;
	}

	double calculatAverage() {
		return calculateSum() / 5.0;
	}

	void displyDetails() {
		System.out.println("Student Name: " + name);
		System.out.println("Student ID: " + id);
		System.out.println("Student Gender: " + gender);
		System.out.println("Total Marks: " + calculateSum());
		System.out.println("Average Marks: " + calculatAverage());
		System.out.println("------------------------------");
	}

}

class Main {
	public static void main(String[] args) {

		Student s1 = new Student();
		s1.name = "P.Sriram";
		s1.id = 101;
		s1.gender = 'M';
		s1.maths = 88;
		s1.english = 99;
		s1.hindi = 98;
		s1.social = 87;
		s1.science = 85;

		Student s2 = new Student();
		s2.name = "Manu";
		s2.id = 101;
		s2.gender = 'F';
		s2.maths = 87;
		s2.english = 79;
		s2.hindi = 95;
		s2.social = 85;
		s2.science = 92;

		s1.displyDetails();
		s2.displyDetails();
	}
}