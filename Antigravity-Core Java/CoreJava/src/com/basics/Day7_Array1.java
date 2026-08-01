package com.basics;

public class Day7_Array1 {
    public static void main(String[] args) {

        int roll_no[];
        int j = 1000;
        roll_no = new int[50];
        roll_no[0] = 101;
        roll_no[1] = 102;
        roll_no[2] = 103;

        for (int i = 0; i < roll_no.length; i++) {
            roll_no[i] = j;
            j++;
        }

        for (int i = 0; i < roll_no.length; i++) {
            System.out.println(roll_no[i]);
        }
    }

}
