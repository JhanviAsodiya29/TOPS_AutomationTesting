package com.oops;

import java.util.Scanner;

class array {
    String name;
    int marks;

    array(String name1, int marks1) {
        name = name1;
        marks = marks1;
    }

    void display() {
        System.out.println(name + marks);
    }
}

public class Day10_ConstructorOfDay10ArrayProgram {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        array a[] = new array[2];

        for (int i = 0; i < a.length; i++) {
            System.out.println("Enter name and marks");
            String name = scan.next();
            int marks = scan.nextInt();
            a[i] = new array(name, marks);

        }

        for (int i = 0; i < a.length; i++) {
            a[i].display();
        }
    }
}
