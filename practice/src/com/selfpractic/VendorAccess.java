package com.selfpractic;

import java.util.Scanner;
import java.util.HashSet;

public class VendorAccess {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 1. Approved Vendor IDs list (Society already allow chese IDs)
        HashSet<String> approvedVendors = new HashSet<>();
        approvedVendors.add("VEND101");
        approvedVendors.add("VEND102");
        approvedVendors.add("VEND103");
        
        // 2. Society lo prasthutham unna vendors ni track cheyadaniki
        HashSet<String> insideSociety = new HashSet<>();
        
        System.out.println("--- Society Gate System Active ---");
        
        while (true) {
            System.out.println("\nEnter Vendor ID to Entry (or type 'EXIT' to stop):");
            String inputId = sc.next().toUpperCase();
            
            if (inputId.equals("EXIT")) {
                break;
            }
            
            // Step 1: Check if the Vendor is Approved
            if (approvedVendors.contains(inputId)) {
                System.out.println("Gate Status: OPEN. Vendor " + inputId + " Allowed Inside.");
                
                // Step 2: Add to inside society list (automatically handles unique entries)
                insideSociety.add(inputId);
            } else {
                // Step 3: Block if incorrect Vendor ID
                System.out.println("Gate Status: BLOCKED! Invalid Vendor ID.");
            }
            
            // Step 4: Display current status of vendors inside the society
            System.out.println("\n--- Current Society Status ---");
            System.out.println("Total Active Vendors Inside: " + insideSociety.size());
            System.out.println("Present Vendor IDs: " + insideSociety);
        }
        
        sc.close();
        System.out.println("System Stopped.");
    }
}
