package com.basics;
// Accept Number from user and check number is positive, negative or zero

import java.util.Scanner;

public class Day3_ConditonalStatementIf_ElseIf {

    public static void main(String[] args) {

        int num1;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Number 1");
        num1 = scan.nextInt();

        if (num1 > 0) {
            System.out.println("Number is positive");

        } else if (num1 < 0) {
            System.out.println("Number is Negative");
        }

        else {
            System.out.println("Number is Zero");
        }
    }

}
