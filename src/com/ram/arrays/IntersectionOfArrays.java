package com.ram.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class IntersectionOfArrays {
    public static void main(String[] args) {
        int arr1[] = {3, 2, 1, 5, 6};
        int arr2[] = {4, 5, 6, 9};

        Set<Integer> set = new HashSet<>();
        for (int a : arr1) set.add(a);

        Set<Integer> resultSet = new HashSet<>();

        for (int b : arr2) {
            if (set.contains(b)) {
                resultSet.add(b);
            }
        }
        Object[] resultArray = resultSet.toArray();

        System.out.println(Arrays.toString(resultArray));

    }
}
