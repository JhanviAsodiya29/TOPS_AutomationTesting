package com.basics;

import java.util.Scanner;

// ---Menu Driven Program 
// 1. Addition
// 2. Substraction
// 3. Division
// 4. Multiplication
// 5. Exit
// Enter your choice 1:
// Enter 2 number 
// 12
// 23
// Addition = 35
public class Day6_MenuDrivenProgram {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int num1, num2, Ans;
        while (true) {
            System.out.println(
                    "1. Addition  \n  2. Subtraction  \n 3.Division  \n 4.Multiplication  \n 5.Exit \n\n Enter Your Choice ");
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter 2 numbers");
                    num1 = scan.nextInt();
                    num2 = scan.nextInt();
                    Ans = num1 + num2;
                    System.out.println("Addtion is" + Ans);
                    break;

                case 2:
                    System.out.println("Enter 2 Numbers");
                    num1 = scan.nextInt();
                    num2 = scan.nextInt();
                    Ans = num1 - num2;
                    System.out.println(" Subtraction is" + Ans);
                    break;

                case 3:
                    System.out.println("Enter 2 Numbers");
                    num1 = scan.nextInt();
                    num2 = scan.nextInt();
                    Ans = num1 / num2;
                    System.out.println("Division is " + Ans);
                    break;

                case 4:
                    System.out.println("Enter 2 Numbers");
                    num1 = scan.nextInt();
                    num2 = scan.nextInt();
                    Ans = num1 * num2;
                    System.out.println("Multiplication is " + Ans);
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Enter valid choice");

            }
        }
    }

}
