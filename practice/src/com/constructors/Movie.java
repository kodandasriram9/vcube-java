package com.constructors;

public class Movie {

	String mname;
	String hero;
	String heroein;
	double budget;
	String driector;
	String productions;

	Movie() {
		System.out.println("No-Arg Constructor called");

	}

	Movie(String driector, String productions) {

		System.out.println("Parameterized-1 Constructor Called");
		this.driector = driector;
		this.productions = productions;
	}

	Movie(String hero, String heroein, double budget) {
		System.out.println("Parameterized-2 Constructor Called");
		this.hero = hero;
		this.heroein = heroein;
		this.budget = budget;
	}

	public static void main(String[] args) {

		Movie m1 = new Movie();
		m1.movieInfo();

		Movie m2 = new Movie("Rajamouil", "D V V");
		m2.movieInfo();

		Movie m3 = new Movie("Ram Charan", "Rakul PrithShing", 50000000.00);
		m3.movieInfo();

	}

	void movieInfo() {
		System.out.println("Movie Name : " + mname);
		System.out.println("Movie Hero : " + hero);
		System.out.println("Movie Heroein : " + heroein);
		System.out.println("Movie Budget : " + budget);
		System.out.println("Movie Director : " + driector);
		System.out.println("Movie Productions house : " + productions);
		System.out.println("***********************************");

	}

}
