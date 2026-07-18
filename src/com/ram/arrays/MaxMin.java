package com.ram.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class MaxMin {

    public static void main(String[] args) {
        int[] x = {7, 1, 3, 5, 2, 8, 6, 9, 4};

        int max = IntStream.of(x).max().getAsInt();
        int min = IntStream.of(x).min().getAsInt();

        System.out.println(max + "=======" + min);

        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);

        int mx = listOfIntegers.stream().max(Comparator.naturalOrder()).get();
        int mn = listOfIntegers.stream().min(Comparator.naturalOrder()).get();

        System.out.println(mx + "====================" + mn);
    }
}
