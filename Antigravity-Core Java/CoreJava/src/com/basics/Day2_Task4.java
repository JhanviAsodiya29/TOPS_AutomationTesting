package com.basics;

import java.util.Scanner;

//Task4 = Ask Data from user = name, mark1,mark2, mark3 and display total with student name.

public class Day2_Task4 {

    public static void main(String[] args) {

        String name;
        int mark1, mark2, mark3, total;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Name");
        name = scan.next();

        System.out.println("Enter Mark1");
        mark1 = scan.nextInt();

        System.out.println("Enter Mark2");
        mark2 = scan.nextInt();

        System.out.println("Enter Mark3");
        mark3 = scan.nextInt();

        total = mark1 + mark2 + mark3;
        System.out.println("Total Marks of " + name + "is " + total);
    }
}
