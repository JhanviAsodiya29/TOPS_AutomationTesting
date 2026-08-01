package com.basics;

import java.util.Scanner;

public class Day6_Task2_CountEvenOdd {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = scan.nextInt();

        int rem;
        int even = 0;
        int odd = 0;
        while (num != 0) {

            rem = num % 10;

            if (rem % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            num = num / 10;
        }

        System.out.println("Even Count = " + even);
        System.out.println("Odd Count = " + odd);
    }

}
