package com.basics;

import java.util.Scanner;

//8
//8*1 = 8
public class Day5_Task2_While_Loop_MultiplicationTable {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number");
        int num1 = scan.nextInt();
        int i = 1;
        while (i <= 10) {
            System.out.println(num1 * i);
            i++;
        }
    }
}
