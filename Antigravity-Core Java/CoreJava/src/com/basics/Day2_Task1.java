package com.basics;

import java.util.Scanner;

//Task1 = Use "- * /" with int
public class Day2_Task1 {

    public static void main(String[] args) {
        int num1, num2, ans;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Number 1");
        num1 = scan.nextInt();

        System.out.println("Enter Number 2");
        num2 = scan.nextInt();

        ans = num1 - num2;
        System.out.println("Subtraction is " + ans);

        ans = num1 * num2;
        System.out.println("Multiplication is " + ans);

        ans = num1 / num2;
        System.out.println("Division is " + ans);
    }

}
