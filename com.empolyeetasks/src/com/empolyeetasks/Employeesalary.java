package com.empolyeetasks;

class Employee {

	String name;
	Double salary;

	Employee() {
		name = "King";
		salary = 5000.0;

		Double pf = salary * 8 / 100;
		Double da = salary * 3 / 100;
		Double gst = salary * 6 / 100;

		Double finalMonthly = salary - pf - gst + da;
		Double annualSalary = finalMonthly * 12;

		System.out.println("Employee Name: " + name);
		System.out.println("Base Salary per month: " + salary);

		System.out.println("PF (8%): " + pf);
		System.out.println("DA (3%): " + da);
		System.out.println("GST (6%): " + gst);

		System.out.println("Final Monthly Salary: " + finalMonthly);
		System.out.println("Annual Salary: " + annualSalary);
	}
}

class Main {
	public static void main(String[] args) {
		Employee e = new Employee(); // auto output
		System.out.println(e);
	}
}
