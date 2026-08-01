package com.basics;

//Write a java program to add array elements
public class Day7_ArrayElements {
    public static void main(String[] args) {

        float numbers[] = { 23f, 45.45f, 65.45f, 756.76f, 57.8768f, 78.67f, 343f, 43.4f, 54.678687f };
        float ans = 0.0f;

        for (int i = 0; i < numbers.length; i++) {
            ans += numbers[i];
        }
        System.out.println("Sum of ans = " + ans);
    }

}
