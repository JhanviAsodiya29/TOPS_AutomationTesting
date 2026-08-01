package com.FileHandling;

import java.io.FileInputStream;

public class Day15_Task1_FileReading_Methods {

    public static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("CoreJava/src/com/FileHandling/Day14_File1.java");
            byte[] b = new byte[10];
            int data = fis.read(b, 0, 5);

            while (data != -1) {
                System.out.println((byte) data);
                data = fis.read(b, 0, 5);
            }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
            System.out.println("Catch Block");

        }

    }

}
