package com.basics;

import java.util.Scanner;

public class Day5_Task3_Do_Loop_MultiplicationTable {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number");
        int num1 = scan.nextInt();

        int i = 1;
        do {
            System.out.println(num1 * i);
            i++;
        } while (i <= 10);
    }
}
