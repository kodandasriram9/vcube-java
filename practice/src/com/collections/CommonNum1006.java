package com.collections;

import java.util.HashSet;

public class CommonNum1006 {
    public static void main(String[] args) {

        HashSet<Integer> set1 = new HashSet<>();
        set1.add(10);
        set1.add(20);
        set1.add(30);
        set1.add(40);
        set1.add(50);

        HashSet<Integer> set2 = new HashSet<>();
        set2.add(30);
        set2.add(40);
        set2.add(60);
        set2.add(70);

        HashSet<Integer> common = new HashSet<>();

        for (int num : set1) {
            if (set2.contains(num)) {
                common.add(num);
            }
        }

        System.out.println("Common Elements = " + common);
    }
}