package com.collections;

import java.util.LinkedList;
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> list = new LinkedList<>();

        System.out.println("Enter number of elements:");
        int n = sc.nextInt();

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        boolean palindrome = true;

        int start = 0;
        int end = list.size() - 1;

        while(start < end) {
            if(!list.get(start).equals(list.get(end))) {
                palindrome = false;
                break;
            }
            start++;
            end--;
        }

        if(palindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        sc.close();
    }
}