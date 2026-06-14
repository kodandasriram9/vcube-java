package com.myfirst;

public class Test_Demo {
	void main(String[] args) throws ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("successfully loaded");

	}
}
