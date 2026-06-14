package com.myfirst;

class Person {
	String name;
String number;
long accountNo;
}

public class {
public static void main(String[] args) {

    Person p1 = new Person();
    p1.name = "Ravi";
    p1.number = "9876543210";
    p1.accountNo = 12345678901L;

    Person p2 = new Person();
    p2.name = "Sita";
    p2.number = "9123456789";
    p2.accountNo = 23456789012L;

    Person p3 = new Person();
    p3.name = "Kiran";
    p3.number = "9988776655";
    p3.accountNo = 34567890123L;

    System.out.println("Person 1:");
    System.out.println("Name: " + p1.name);
    System.out.println("Number: " + p1.number);
    System.out.println("Account No: " + p1.accountNo);

    System.out.println("\nPerson 2:");
    System.out.println("Name: " + p2.name);
    System.out.println("Number: " + p2.number);
    System.out.println("Account No: " + p2.accountNo);

    System.out.println("\nPerson 3:");
    System.out.println("Name: " + p3.name);
    System.out.println("Number: " + p3.number);
    System.out.println("Account No: " + p3.accountNo);
}
}