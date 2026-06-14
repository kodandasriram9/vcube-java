package com.personalloan;

import java.util.Scanner;

public class PersonalLoan {

	static Scanner sc = new Scanner(System.in);

	double getEmployeeSalary() {
		System.out.println("Enter your Salary");
		double salary = sc.nextDouble();

		return salary;
	}

	int getEmployeeage() {
		System.out.println("Enter Your age");
		int age = sc.nextInt();
		return age;
	}

	int getCibilScore() {
		System.out.println("Enter your CIBIL Score:");
		int cibil = sc.nextInt();
		return cibil;
	}

	double roiInfo() {

		double roi = 12.0;

		int cibilScore = getCibilScore();

		if (cibilScore >= 300 && cibilScore <= 599) {
			System.out.println("Poor Score");
			roi = 11.0;
		} else if (cibilScore >= 600 && cibilScore <= 699) {
			System.out.println("Fair Score");
			roi = 10.0;
		} else if (cibilScore >= 700 && cibilScore <= 749) {
			System.out.println("Good Score");
			roi = 9.0;
		} else if (cibilScore >= 750 && cibilScore <= 900) {
			System.out.println("Excellent Score");
			roi = 8.0;
		} else {
			System.out.println("Invalid CIBIL Score");
		}

		return roi;
	}

	boolean validateAadhar(String aadhar) {
		return aadhar.matches("\\d{12}");
	}

	boolean validatePAN(String pan) {
		return pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}");
	}

	boolean validatePhone(String phone) {
		return phone.matches("[6-9][0-9]{9}");
	}

	String getAddressInfo() {

		sc.nextLine();

		System.out.println("Enter Flat Number:");
		String flat = sc.nextLine();

		System.out.println("Enter Plot Number:");
		String plot = sc.nextLine();

		System.out.println("Enter Street Name:");
		String street = sc.nextLine();

		System.out.println("Enter City Name:");
		String city = sc.nextLine();

		System.out.println("Enter Pincode:");
		long pin = sc.nextLong();

		sc.nextLine();

		System.out.println("Enter State:");
		String state = sc.nextLine();

		String address = "Flat No: " + flat + ", Plot No: " + plot + ", Street: " + street + ", City: " + city
				+ ", Pin: " + pin + ", State: " + state;

		return address;
	}

	void getPersonalDocumentInfo() {
		System.out.println("All Personal Loan Documents Verified Successfully");
	}

	public static void main(String[] args) {

		System.out.println("Welcome to HDFC Banking Personal Loan");

		PersonalLoan p1 = new PersonalLoan();

		double salary = p1.getEmployeeSalary();
		int age = p1.getEmployeeage();

		System.out.println("Enter Aadhaar Number:");
		String aadhar = sc.next();

		System.out.println("Enter PAN Number:");
		String pan = sc.next();

		System.out.println("Enter Phone Number:");
		String phone = sc.next();

		int cibil = p1.getCibilScore();

		if (salary >= 100000 && cibil >= 700 && cibil <= 900 && age >= 25 && p1.validateAadhar(aadhar)
				&& p1.validatePAN(pan) && p1.validatePhone(phone)) {

			System.out.println("Congratulations!");
			System.out.println("You are eligible for Personal Loan");

			double roi = p1.roiInfo();

			System.out.println("Your Loan ROI is: " + roi + "%");

			System.out.println("Enter Address Details:");

			String address = p1.getAddressInfo();

			System.out.println("Customer Address is:");
			System.out.println(address);

			p1.getPersonalDocumentInfo();

		} else {
			System.out.println("You are not eligible for Personal Loan. Try again later.");
		}
	}
	
}
