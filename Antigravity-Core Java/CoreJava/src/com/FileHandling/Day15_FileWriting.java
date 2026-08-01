package com.FileHandling;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class Day15_FileWriting {

    public static void main(String[] args) {

        try {

            FileOutputStream fos = new FileOutputStream(
                    "CoreJava/src/com/FileHandling/practice.txt", true);
            String str = "Jhanvi";
            byte[] data = str.getBytes();
            fos.write(data);
            System.out.println("Try");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Catch");

        }

    }

}
