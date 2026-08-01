package com.basics;

import java.util.Scanner;

public class Day6_CountNoOfDigits {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int rem, count = 0;
        System.out.println("Enter a Number");
        int num = scan.nextInt();

        while (num != 0) {
            rem = num % 10;
            System.out.println("rem =" + rem);
            count++;
            num = num / 10;
            System.out.println("Num =" + num);

        }
        System.out.println("No of Digits are" + count);

    }

}
