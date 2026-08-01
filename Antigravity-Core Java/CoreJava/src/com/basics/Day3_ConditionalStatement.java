package com.basics;

import java.util.Scanner;

//Day3 = Program to accept 2 numbers from user and display greater number
public class Day3_ConditionalStatement {
    public static void main(String[] args) {

        int num1, num2;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Number 1");
        num1 = scan.nextInt();

        System.out.println("Enter Number 2");
        num2 = scan.nextInt();

        if (num1 > num2) {
            System.out.println("Greater Number is " + num1);

        } else {
            System.out.println("Greater Number is " + num2);
        }
    }
}
