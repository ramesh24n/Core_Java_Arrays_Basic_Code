package com.ram.arrays;

public class SumOfDiagonalsOf2DArray {

    public static void main(String[] args) {
        int arr[][] =
                {
                        {1, 2, 3},
                        {4, 5, 6},
                        {7, 8, 9}
                };
        sumOfDiagonals(arr);

        int matrix[][] =
                {
                        {1, 2, 3, 4},
                        {5, 6, 7, 8},
                        {9, 10, 11, 12},
                        {13, 14, 15, 16}
                };
        sumOfDiagonals(matrix);
    }

    private static void sumOfDiagonals(int[][] arr) {
        //principle diagonal
        int pd = 0;
        //secondary diagonal
        int sd = 0;
        int len = arr.length;
        for (int i = 0; i < len; i++) {

            for (int j = 0; j < len; j++) {
                if (i == j) {
                    pd += arr[i][j];
                }

                if ((i + j) == len - 1) {
                    sd += arr[i][j];
                }
            }

        }

        System.out.println("Principle Diagonal SUM:- " + pd);
        System.out.println("Secondary Diagonals Sum:- " + sd);
    }
}
