package com.ram.arrays;

import java.util.HashSet;
import java.util.Set;

public class TripletSum {

    public static void main(String[] args) {

        int[] arr = {1, 4, 45, 6, 10, 8};
        int target = 13;

        if (hasTripletSum(arr, target)) {
            System.out.println("Approach1: triplet sum is true");
        } else {
            System.out.println("Approach1: triplet sum is false");
        }

        //approach-2
        if (tripletSum(arr, target)) {
            System.out.println("Approach2: triplet sum is true");
        } else {
            System.out.println("Approach2: triplet sum is false");
        }

    }

    //Approach-2
    private static boolean tripletSum(int[] arr, int target) {
        //element 1
        for (int i = 0; i < arr.length - 2; i++) {

            //second element to store set
            Set<Integer> set = new HashSet<>();

            //third  element

            for (int j = i + 1; j < arr.length; j++) {
                int secondElement = target - arr[i] - arr[j];
                if (set.contains(secondElement)) {

                    System.out.println("Approach2: Triplet elements {}  " + arr[i] + ", " + secondElement + ", " + arr[j]);

                    return true;
                }
                set.add(arr[j]);
            }
        }
        return false;
    }

    //Approach-1
    private static boolean hasTripletSum(int[] arr, int sum) {

        for (int i = 0; i < arr.length - 2; i++) {

            for (int j = i + 1; j < arr.length - 1; j++) {

                for (int k = j + 1; k < arr.length; k++) {

                    if (sum == (arr[i] + arr[j] + arr[k])) {
                        System.out.println("Triplet elements {}  " + arr[i] + ", " + arr[j] + ", " + arr[k]);

                        return true;
                    }
                }
            }
        }
        return false;
    }
}
