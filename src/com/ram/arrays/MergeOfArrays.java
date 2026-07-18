package com.ram.arrays;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MergeOfArrays {

    public static void main(String[] args) {
        int arr[] = {1, 6, 3, 4, 5, 9, 7, 2, 8};
        List<Integer> list = Arrays.stream(arr).sorted().boxed().collect(Collectors.toList());
        System.out.println(list);

        int a[] = {3, 2, 4, 1, 9};
        int b[] = {8, 6, 5, 7, 10};
        int[] result = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
        System.out.print(result);
        List<Integer> sortedList = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).boxed().sorted().distinct().collect(Collectors.toUnmodifiableList());
        System.out.println(sortedList);
    }
}