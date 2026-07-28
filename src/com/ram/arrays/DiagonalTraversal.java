package com.ram.arrays;

public class DiagonalTraversal {
    public static void main(String[] args) {
        int arr[][] =
                {
                        {1, 2, 3},
                        {4, 5, 6},
                        {7, 8, 9}
                };
        diagonalTraversal(arr);
        System.out.println();
        System.out.println("+++++++++++++++==========================++++++++++++++++");
        int matrix[][] =
                {
                        {1, 2, 3, 4},
                        {5, 6, 7, 8},
                        {9, 10, 11, 12},
                        {13, 14, 15, 16}
                };

        diagonalTraversal(matrix);
        System.out.println();
        System.out.println("Array Traversal With Single loop");
        diagonalTraversalWithSingleLoop(matrix);
        System.out.println();
        diagonalTraversalWithSingleLoop(arr);
    }

    private static void diagonalTraversalWithSingleLoop(int[][] matrix) {

        int n = matrix.length;
        int m = matrix[0].length;

        for (int i = 0; i < m + n - 1; i++) {

            int row = i < n ? 0 : i - n + 1;
            int col = i < n ? i : n - 1;

            while (row < n && col >= 0) {
                System.out.print(matrix[row][col] + " ");
                row++;
                col--;
            }
        }
        System.out.println();
    }

    private static void diagonalTraversal(int[][] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int k = 0;
            int l = i;
            while (k < n && l >= 0) {
                System.out.print(arr[k][l] + " ");
                k++;
                l--;
            }


        }

        for (int i = 1; i < n; i++) {
            int k = i;
            int l = n - 1;
            while (k < n && k >= 0) {
                System.out.print(arr[k][l] + " ");
                k++;
                l--;
            }
        }
    }
}
