package com.ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Day14_Exception1 {
    public static void main(String[] args) throws FileNotFoundException, IOException, Exception {

        Scanner scan = new Scanner(System.in);
        FileInputStream fis = null;
        try {
            fis = new FileInputStream("C:\\Users\\JHANVI\\Downsdfdsloads\\Jhanvi_Asodiya_Resume.pdf"); // FilenotFound
            fis.read(); // IOException

            System.out.println("first");
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            e.printStackTrace();
        }
        // catch (IOException e) {
        // System.out.println("IO exception");
        // e.printStackTrace();
        // }
        // catch (Exception e) {
        // System.out.println("Print this");
        // e.printStackTrace();
        // }
        finally {
            System.out.println("Finally");
            fis.close();
        }
    }
}
