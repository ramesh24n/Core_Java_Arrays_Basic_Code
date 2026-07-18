package com.ram.arrays;

public class SumOf2ElementsInAnArrayIsTargetedElement {
    public static void main(String[] args) {

        int array[] = {2, 6, 5, 7, 9, 4, 3, 8};

        // int x[]={2,4,1,5,3,8,7,6,9};


        int target = 9;

        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {

                if (target == array[i] + array[j]) {
                    System.out.println("Sum of 2 elements: " + array[i] + "===" + array[j] + "{} in an array is targeted Element:{} " + target);
                }
            }
        }
    }
}
