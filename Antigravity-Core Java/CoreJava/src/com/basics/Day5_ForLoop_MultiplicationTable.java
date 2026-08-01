package com.basics;

//8
//8*1 = 8
import java.util.Scanner;

public class Day5_ForLoop_MultiplicationTable {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number");
        int num1 = scan.nextInt();

        // int mul = 1;
        for (int i = 1; i <= 10; i++) {
            int mul = num1 * i;
            System.out.println(num1 + "* " + i + "=" + mul);
        }
    }
}
