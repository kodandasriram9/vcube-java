package com.constructors;

public class ConstructodemoCar {

	String car;
	String model;
	String colour;
	double price;

	ConstructodemoCar(String car, String model, String colour, double price) {
		System.out.println(" Paramerterized Constructor Called");
		this.car = car;
		this.model = model;
		this.colour = colour;
		this.price = price;
	}

	public ConstructodemoCar() {
	}

	public static void main(String[] args) {
		ConstructodemoCar c1 = new ConstructodemoCar("Scoda", "B12", "Red", 1000000.00);
		c1.see();
		ConstructodemoCar c2 = new ConstructodemoCar();
		c2.see();
		
	}

	void see() {
		System.out.println("Name of the car: " + car);
		System.out.println("Model of the car: " + model);
		System.out.println("Colour of the car: " + colour);
		System.out.println("Price of the car: " + price);
	}

}
