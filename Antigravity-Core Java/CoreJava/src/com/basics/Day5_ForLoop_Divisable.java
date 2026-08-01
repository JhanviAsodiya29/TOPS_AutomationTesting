package com.basics;

import java.util.Scanner;

public class Day5_ForLoop_Divisable {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // We have checked for single number

        // System.out.println("Enter a Number");
        // int num1 = scan.nextInt();

        // if (num1 % 7 == 0) {
        // System.out.println("Number is Divisable by 7 ");
        // } else {
        // System.out.println("Number is not divisable by 7");
        // }

        // Find those numbers who is divisable by 7 b/w 1 to 100

        // for (int i = 1; i <= 100; i++) {
        // if (i % 7 == 0) {
        // System.out.println(i + "is divisable by 7");
        // }

        // }

        // Find those numbers who is divisable by 3 and 7 b/w 1000 and 2000

        for (int i = 1000; i <= 2000; i++) {
            if (i % 3 == 0 && i % 7 == 0) {
                System.out.println(i + "Number is divisable by 3 and 7");
            }
        }
    }
}
