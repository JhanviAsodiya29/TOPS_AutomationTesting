package com.basics;

import java.util.Scanner;

public class Day8_DynamicArray {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Number of elements");
        int size = scan.nextInt();
        int arraynum[] = new int[size];

        for (int i = 0; i < arraynum.length; i++) {
            System.out.println("Enter a number");
            arraynum[i] = scan.nextInt();
        }

        System.out.println("You have entered");
        for (int i = 0; i < arraynum.length; i++) {
            System.out.println(arraynum[i]);
        }
    }

}
