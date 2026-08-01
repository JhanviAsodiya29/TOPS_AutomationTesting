package com.basics;

import java.util.Scanner;

// If user enter even number then print table otherwise give a message enter only even number

public class Day5_Task1 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Even Number");
        int num1 = scan.nextInt();

        if (num1 % 2 == 0) {
            for (int i = 1; i <= 10; i++) {
                System.out.println(num1 * i);
            }

        } else {
            System.out.println("Enter even Number Only");
        }
    }
}
