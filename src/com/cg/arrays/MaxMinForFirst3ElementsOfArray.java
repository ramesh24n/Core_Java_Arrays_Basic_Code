package com.cg.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;

public class MaxMinForFirst3ElementsOfArray {
    public static void main(String[] args) {
        int x[] = {45, 12, 56, 15, 24, 75, 31, 89};

        IntStream.of(x).sorted().limit(3).forEach(System.out::println);
        System.out.println("============1==============");

        IntStream.of(x).mapToLong(c -> (char) c).boxed().sorted(Comparator.comparingLong(Long::reverse)).
                limit(3).forEach(System.out::println);
        System.out.println("===================ee===============");
        var list = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
        list.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);
        System.out.println("=============2=============");
        list.stream().sorted().limit(3).forEach(System.out::println);


    }
}
