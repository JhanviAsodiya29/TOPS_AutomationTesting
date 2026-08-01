package com.basics;

//Print number is even or odd
public class Day7_ArrayEvenOdd {

    public static void main(String[] args) {
        int num[] = { 121, 345, 23, 567, 978, 342, 234, 456, 89, 890 };

        for (int i = 0; i < num.length; i++) {
            if (num[i] % 2 == 0) {
                System.out.println(num[i] + " is Even");
            } else {
                System.out.println(num[i] + " is Odd");
            }
        }
    }
}
