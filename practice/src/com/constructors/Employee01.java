package com.constructors;

public class Employee01 {
	String eid;
	String ename;
	double salary;

//	Employee01() {
//		System.out.println("No arg Constructor Called ");
//		eid = "JSF-101";
//		ename = "SriRam";
//		salary = 6000000.00;
//	}

	Employee01(String eid, String ename, double salary) {
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
	}

	public static void main(String[] args) {

		System.out.println("Main Method Started");
		Employee01 e1 = new Employee01("JSF-101", "Sriram", 600000.00);
		e1.display();
		System.out.println("Main Method Ended");

	}

	void display() {
		System.out.println("Employee ID : " + eid);
		System.out.println("Employee Name : " + ename);
		System.out.println("Employee Salary : " + salary);
	}

}
