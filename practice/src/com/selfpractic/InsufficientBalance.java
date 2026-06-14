package com.selfpractic;

public class InsufficientBalance extends Exception {

	public InsufficientBalance() {
		super("Insufficient Funds");
	}
}
