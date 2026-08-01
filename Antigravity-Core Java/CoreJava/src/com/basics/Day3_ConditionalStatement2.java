package com.basics;

import java.util.Scanner;

// Accept Number from user and check number is positive or negative
public class Day3_ConditionalStatement2 {

    public static void main(String[] args) {

        int num1;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Number 1");
        num1 = scan.nextInt();

        if (num1 > 0) {
            System.out.println("Number is Positive");
        } else {
            System.out.println("Numebr is Negative");
        }
    }

}
