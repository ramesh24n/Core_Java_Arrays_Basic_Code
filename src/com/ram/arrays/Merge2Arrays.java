package com.ram.arrays;

import java.util.Arrays;

public class Merge2Arrays {
    public static void main(String[] args) {
        int a[] = {3, 2, 4, 1, 9};
        int b[] = {8, 6, 5, 7, 10};
        mergeArrays(a, b);
/*
        for (int k = 0; k < c.length; k++) {
            System.out.print(c[k] + " ");
        }*/
    }

    /**
     * @param a
     * @param b
     */
    private static void mergeArrays(int[] a, int[] b) {
        int c[] = new int[a.length + b.length];
        int cnt = 0;

        for (int i = 0; i < a.length; i++) {

            c[cnt] = a[i];
            cnt++;
        }

        for (int j = 0; j < b.length; j++) {
            c[cnt++] = b[j];

        }

        System.out.print(Arrays.toString(c));
    }
}
