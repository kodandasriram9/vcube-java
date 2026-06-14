package com.selfpractic;

import java.util.Scanner;

public class StudentAverageMarks {
    
    public static double calculateAverage(int[] marks) {
        int numberOfSubjects = marks.length;
        
        if (numberOfSubjects == 0) {
            throw new ArithmeticException("Number of subjects cannot be zero.");
        }
        
        int totalMarks = 0;
        for (int mark : marks) {
            totalMarks += mark;
        }
        
        return (double) totalMarks / numberOfSubjects;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();
        
        System.out.print("Enter number of subjects: ");
        int numberOfSubjects = scanner.nextInt();
        
        int[] marks = new int[numberOfSubjects];
        
        for (int i = 0; i < numberOfSubjects; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            marks[i] = scanner.nextInt();
        }
        
        try {
            double average = calculateAverage(marks);
            System.out.println("\n--- Result ---");
            System.out.println("Student Name   : " + studentName);
            System.out.println("Total Subjects : " + numberOfSubjects);
            
            int total = 0;
            for (int mark : marks) total += mark;
            System.out.println("Total Marks    : " + total);
            System.out.printf("Average Marks  : %.2f%n", average);
            
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
