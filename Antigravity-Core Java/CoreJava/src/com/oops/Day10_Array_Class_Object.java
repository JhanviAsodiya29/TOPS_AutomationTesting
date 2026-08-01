package com.oops;

import java.util.Scanner;

class bacancy {
    String name, email;
    int age;

    void getDetails(String name1, String email1, int age1) {
        name = name1;
        email = email1;
        age = age1;
    }

    void display() {
        System.out.println(name + email + age);
    }

}

public class Day10_Array_Class_Object {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        bacancy b1[] = new bacancy[4];

        String name, email;
        int age;

        for (int i = 0; i < b1.length; i++) {
            b1[i] = new bacancy();
            System.out.println("Enter a name, email and age");
            name = scan.next();
            email = scan.next();
            age = scan.nextInt();
            b1[i].getDetails(name, email, age);
        }
        for (int i = 0; i < b1.length; i++) {
            b1[i].display();
        }
    }

}
