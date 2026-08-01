package com.basics;

import java.util.Scanner;

//Ask age for user, user is eligible for voting or not

public class Day3_ConditionalStatement3 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter age");
        int age = scan.nextInt();

        if (age >= 18) {
            System.out.println("User is eligible for voting");
        } else {
            System.out.println("User is not eligible for voting");
        }
    }
}
