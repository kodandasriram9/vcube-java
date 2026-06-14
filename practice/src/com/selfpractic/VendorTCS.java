package com.selfpractic;

import java.util.Scanner;

public class VendorTCS {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Allowed vendor IDs
		String[] allowedVendors = { "V101", "V102", "V103", "V104" };

		// Vendors inside society
		String[] insideVendors = new String[10];

		int count = 0;

		while (true) {

			System.out.println("\nEnter Vendor ID (or type exit): ");
			String vendorId = sc.nextLine();

			if (vendorId.equalsIgnoreCase("exit")) {
				break;
			}

			boolean isValid = false;

			// Check valid vendor ID
			for (int i = 0; i < allowedVendors.length; i++) {

				if (allowedVendors[i].equals(vendorId)) {
					isValid = true;
					break;
				}
			}

			if (!isValid) {
				System.out.println("Gate Blocked : Invalid Vendor ID");
				continue;
			}

			// Check already inside
			boolean alreadyInside = false;

			for (int i = 0; i < count; i++) {

				if (insideVendors[i].equals(vendorId)) {
					alreadyInside = true;
					break;
				}
			}

			if (alreadyInside) {

				System.out.println("Gate Blocked : Vendor already inside");

			} else {

				insideVendors[count] = vendorId;
				count++;

				System.out.println("Gate Opened : Vendor entered successfully");
			}

			// Display vendors inside
			System.out.println("Total Vendors Inside : " + count);

			System.out.print("Vendor IDs Inside : ");

			if (count == 0) {

				System.out.println("None");

			} else {

				for (int i = 0; i < count; i++) {
					System.out.print(insideVendors[i] + " ");
				}

				System.out.println();
			}
		}

		sc.close();
	}
}