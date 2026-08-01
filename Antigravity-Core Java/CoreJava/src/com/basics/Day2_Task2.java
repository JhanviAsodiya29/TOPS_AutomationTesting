package com.basics;
//Task2 = Use "- * /" with float

import java.util.Scanner;

public class Day2_Task2 {

    public static void main(String[] args) {
        float num1, num2, ans;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Number 1");
        num1 = scan.nextFloat();

        System.out.println("Enter Number 2");
        num2 = scan.nextFloat();

        ans = num1 - num2;
        System.out.println("Subtraction is " + ans);

        ans = num1 * num2;
        System.out.println("Multiplication is " + ans);

        ans = num1 / num2;
        System.out.println("Division is " + ans);
    }
}
