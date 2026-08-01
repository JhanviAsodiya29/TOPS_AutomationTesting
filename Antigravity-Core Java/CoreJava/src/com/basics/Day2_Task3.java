package com.basics;

import java.util.Scanner;

//Task3 = Ask Data from user(Name, Email, Dept_name, Salary, Age) and display on console.

public class Day2_Task3 {
    public static void main(String[] args) {
        String name, email, dept_name;
        int age;
        float salary;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Name");
        name = scan.next();

        System.out.println("Enter Email");
        email = scan.next();

        System.out.println("Enter Department Name");
        dept_name = scan.next();

        System.out.println("Enter Age");
        age = scan.nextInt();

        System.out.println("Enter Salray");
        salary = scan.nextFloat();

        System.out.println("You have entered a Name =" + name);
        System.out.println("You have entered a Email = " + email);
        System.out.println("You have entered Department  Name = " + dept_name);
        System.out.println("You have entered age = " + age);
        System.out.println("You have entered salary = " + salary);

    }

}
