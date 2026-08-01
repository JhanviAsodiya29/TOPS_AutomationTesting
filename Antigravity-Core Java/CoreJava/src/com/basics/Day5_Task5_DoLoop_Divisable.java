package com.basics;

import java.util.Scanner;

public class Day5_Task5_DoLoop_Divisable {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number");
        int num1 = scan.nextInt();

        int i = 1;
        do {
            if (num1 % 7 == 0 && num1 % 3 == 0) {
                System.out.println("Divisable by 7");
            } else {
                System.out.println("Not divisable by 7");
            }
            i++;
        } while (i <= 100);
    }
}
