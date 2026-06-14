package com.constructors;

public class Book {

	String BookName;
	String AuthorName;
	double Price;
	String ReleasedOn;

	Book(String BookName, String AuthorName, double Price, String ReleasedOn) {
		
		System.out.println("***************");
		System.out.println("Four Constructor Called");
		System.out.println("BOok Name : " + BookName);
		System.out.println("Author Name : " + AuthorName);
		System.out.println("Book Price : " + Price);
		System.out.println("Released Date : " + ReleasedOn);

	}

	Book(String BookName, String AuthorName, double Price) {
		this(BookName, AuthorName, Price, "08-06-2026");
		System.out.println("Third Constructor Called");

	}

	Book(String BookName, String AuthorName) {
		this(BookName, AuthorName, 499.00);
		System.out.println("***************");

		System.out.println("Two Args Constructor Called");

	}

	Book(String BookName) {
		this(BookName, "James Clear");
		System.out.println("***************");

		System.out.println("One Args Constructor Called");

	}

	Book() {
		this("Atomic Habits");
		System.out.println("***************");

		System.out.println("No Arg Called");

	}

	public static void main(String[] args) {
		System.out.println("Main mathod Started");
		Book b1 = new Book();
		
		System.out.println("***************");

	}

}
