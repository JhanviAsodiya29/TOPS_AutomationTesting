package com.basics;

import java.util.Scanner;

public class Day8_TwoDimensionalArray {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int matrix[][] = new int[2][2];
        // each row have 2 columns so loop will nested
        int sum = 0;
        // this loop is for row
        for (int i = 0; i < matrix.length; i++) {
            // this loop is for columns

            for (int j = 0; j < matrix[i].length; j++) {
                System.out.println("Enter a value");
                matrix[i][j] = scan.nextInt();
                sum += matrix[i][j];
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Sum of matrix is " + sum);
    }
}
