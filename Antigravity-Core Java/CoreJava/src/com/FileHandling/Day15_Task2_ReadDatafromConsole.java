package com.FileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Scanner;

public class Day15_Task2_ReadDatafromConsole {

    public static void main(String[] args) {
        try {

            FileOutputStream fos = new FileOutputStream("CoreJava/src/com/FileHandling/practice.txt");
            Scanner scan = new Scanner(System.in);

            // Write 'END' to end the data
            String data = "";
            while (data != "END") {

                System.out.println("Enter Data");
                data = scan.next();
                if (data.equals("END")) {
                    break;
                }
                byte[] b = data.getBytes();
                fos.write(b);
            }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
            System.out.println("Catch");

        }
    }
}
