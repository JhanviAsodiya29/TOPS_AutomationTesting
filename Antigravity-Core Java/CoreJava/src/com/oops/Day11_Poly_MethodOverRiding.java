package com.oops;

class shape {
    int calculateArea() {
        return 0;
    }
}

class rectangle extends shape {
    int length, width;

    rectangle(int l, int w) {

        length = l;
        width = w;

    }

    @Override
    int calculateArea() {
        return length * width;
    }
}

class square extends shape {
    int side;

    square(int s) {
        side = s;
    }

    @Override
    int calculateArea() {
        return side * side;
    }
}

public class Day11_Poly_MethodOverRiding {

    public static void main(String[] args) {
        rectangle obj = new rectangle(10, 20);
        System.out.println("Area of rectangle" + obj.calculateArea());

        square obj1 = new square(50);
        System.out.println("Area of square is" + obj1.calculateArea());
    }
}
