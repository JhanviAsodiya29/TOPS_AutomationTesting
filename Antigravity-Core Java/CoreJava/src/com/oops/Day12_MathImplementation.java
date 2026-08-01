package com.oops;

public class Day12_MathImplementation implements Day12_MathInterface {
    @Override
    public int addition(int a, int b) {
        // TODO Auto-generated method stub
        return a + b;
    }

    @Override
    public int subtraction(int a, int b) {
        // TODO Auto-generated method stub
        return a - b;
    }

    @Override
    public int multiplication(int a, int b) {
        // TODO Auto-generated method stub
        return a * b;
    }

    @Override
    public int division(int a, int b) {
        // TODO Auto-generated method stub
        return a / b;
    }

    public static void main(String[] args) {
        Day12_MathImplementation obj = new Day12_MathImplementation();
        System.out.println("Addition: " + obj.addition(10, 20));
        System.out.println("Subtraction: " + obj.subtraction(10, 20));
        System.out.println("Multiplication: " + obj.multiplication(10, 20));
        System.out.println("Division: " + obj.division(10, 20));
    }
}
