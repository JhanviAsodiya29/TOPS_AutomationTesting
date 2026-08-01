package com.basics;

import java.util.Scanner;

//Day3 = Print a Grade , Total_Marks,  100-70 - Grade A, 69-50 B, 49-35 C, Other wise Fail
public class Day3_LogicalOperators {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Total Marks");
        int total_Marks = scan.nextInt();

        if (total_Marks > 0) {
            if (total_Marks <= 100 && total_Marks >= 70) {
                System.out.println("Grade A");
            } else if (total_Marks <= 69 && total_Marks >= 50) {
                System.out.println("Grade B");
            } else if (total_Marks <= 49 && total_Marks >= 35) {
                System.out.println("Grade C");
            } else {
                System.out.println("Fail");
            }
        } else {
            System.out.println("Enter Valid Marks");
        }
    }
}