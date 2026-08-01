package com.basics;

import java.util.Scanner;

//Day3 = Relational Operators

public class Day3_RelationalOperators {
    public static void main(String[] args) {

        int num1, num2;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Number 1 ");
        num1 = scan.nextInt();

        System.out.println("Enter Number 2");
        num2 = scan.nextInt();

        System.out.println(num1 + " >=" + num2 + " is " + (num1 >= num2));
        System.out.println(num1 + " >" + num2 + " is " + (num1 > num2));
        System.out.println(num1 + " <=" + num2 + " is " + (num1 <= num2));
        System.out.println(num1 + " <" + num2 + " is " + (num1 < num2));
        System.out.println(num1 + " ==" + num2 + " is " + (num1 == num2));
        System.out.println(num1 + " !=" + num2 + " is " + (num1 != num2));

    }
}
