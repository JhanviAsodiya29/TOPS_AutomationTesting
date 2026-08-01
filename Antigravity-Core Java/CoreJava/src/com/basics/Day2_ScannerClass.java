package com.basics;

//Day2_Scanner Class = Enter Data from User(Name, Email, Dept_name, Salary, Age) and display on console.

import java.util.Scanner;

public class Day2_ScannerClass {
    public static void main(String[] args) {
        String name, email;
        int age;
        long c_no;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Name");
        name = scan.next();

        System.out.println("Enter Email");
        email = scan.next();

        System.out.println("Enter age");
        age = scan.nextInt();

        System.out.println("Enter Contact No");
        c_no = scan.nextLong();

        System.out.println("You have entered" + "\t" + name);
        System.out.println("You have entered" + "\t" + email);
        System.out.println("You have entered" + "\t" + age);
        System.out.println("You have entered" + "\t" + c_no);

    }

}
