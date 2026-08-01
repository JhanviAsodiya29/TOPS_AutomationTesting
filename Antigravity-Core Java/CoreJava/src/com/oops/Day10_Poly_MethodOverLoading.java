package com.oops;

public class Day11_Poly_MethodOverLoading {

    int addition(int a, int b) {
        return a + b;
    }

    int addition(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Day11_Poly_MethodOverLoading obj = new Day11_Poly_MethodOverLoading();
        System.out.println(obj.addition(10, 20));
        System.out.println(obj.addition(10, 20, 30));
        System.out.println("This is friday");
        System.out.println(456);
    }
}
