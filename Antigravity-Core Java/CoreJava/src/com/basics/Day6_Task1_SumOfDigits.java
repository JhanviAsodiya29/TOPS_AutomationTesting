package com.basics;
//Sum of Digits = 3456 = 3+4+5+6=18

import java.util.Scanner;

public class Day6_Task1_SumOfDigits {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int rem, sum = 0;
        System.out.println("Enter a Number");
        int num = scan.nextInt();

        while (num != 0) {
            rem = num % 10;
            System.out.println("rem = " + rem);
            sum = sum + rem;
            num = num / 10;
            System.out.println("num = " + num);
            // count++;

        }
        System.out.println("Sum of Digits are = " + sum);
    }
}
