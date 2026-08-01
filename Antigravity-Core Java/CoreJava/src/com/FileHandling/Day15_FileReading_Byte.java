package com.FileHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Day15_FileReading_Byte {
    public static void main(String[] args) {
        try {
            FileInputStream fs = new FileInputStream("CoreJava/src/com/FileHandling/Day14_File1.java");
            int data = fs.read();
            while (data != -1) {
                System.out.print((char) data);
                data = fs.read();

            }
        } catch (Exception e) {
            System.out.println("First");
            e.printStackTrace();

        }
    }
}
