package com.basics;

import java.util.Scanner;

// Find those numbers who is divisable by 7 b/w 1 to 100

public class Day5_Task4_WhileLoop_Divisable {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a  Number");
        int num1 = scan.nextInt();

        int i = 1;
        while (i <= 100) {
            if (num1 % 7 == 0) {
                System.out.println("Divisable by 7");
                i++;
            } else {
                System.out.println("Not divisable");
                i++;
            }

        }
    }
}
