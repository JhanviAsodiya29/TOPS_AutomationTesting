package com.FileHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class FileRead_char {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader(
                    "C:\\Users\\JHANVI\\Desktop\\TOPS_Automation\\Automation Testing_Practice\\PracticeDayWise\\CoreJava\\src\\com\\ExceptionHandling\\Day14_Exception1.java");
            // System.out.println((char) fr.read());
            // System.out.println((char) fr.read());

            // System.out.println((char) fr.read());

            char buffer[] = new char[50];
            fr.read(buffer);
            String str = new String(buffer);
            System.out.println(str);

        } catch (Exception e) {
            System.out.println("First");
            e.printStackTrace();

        }
    }
}
