package com.basics;

//Day2_Arithmatic Operator = Use "+" with int

import java.util.Scanner;

public class Day2_ArithmaticOperator {
    public static void main(String[] args) {
        int num1, num2, ans;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Number 1 ");
        num1 = scan.nextInt();

        System.out.println("Enter Number 2");
        num2 = scan.nextInt();

        ans = num1 + num2;
        System.out.println("Addition is = " + ans);

    }

}
