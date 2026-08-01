package com.basics;

public class Day4_Assignment_IncrementOperator {

    public static void main(String[] args) {
        int a = 10;
        a += 5;
        System.out.println("Value of A =" + a);

        int b = 20;
        b -= 5;
        System.out.println("Value of B = " + b);

        int c = 30;
        c *= 6;
        System.out.println("Value of C " + c);

        int d = 50;
        c /= 9;
        System.out.println("Value of D" + d);

        int e = 100, ans;
        ans = e++; // "e = oprand" "++ operator"
        System.out.println("Value of e" + e + "Value of ans" + ans);

    }
}
