package com.basics;

import java.util.Scanner;

public class Day6_PrimeNumber {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Number");
        int num = scan.nextInt();

        for (int i = 2; i < num; i++) {

            if (num % i == 0) {
                System.out.println(num + "not a prime number");
                break;
            } else {
                System.out.println(num + "prime number");
                // break;
            }
        }
    }

}
