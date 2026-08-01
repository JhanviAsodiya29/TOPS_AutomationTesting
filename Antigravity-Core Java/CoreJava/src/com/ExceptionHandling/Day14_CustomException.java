package com.ExceptionHandling;

import java.util.Scanner;

class InvalidLength extends Exception {
    public InvalidLength(String msg) {
        System.out.println(msg);
    }
}

public class Day14_CustomException {

    public static void main(String[] args) throws InvalidLength {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a name");
        String name = scan.next();

        if (name.length() < 5)
            throw new InvalidLength("Invalid name");
        System.out.println("Your name is" + name);

    }
}
