package com.oops;

class A {
    void greet() {
        System.out.println("Hello from A");
    }
}

class B extends A {
    void greet2() {
        System.out.println("Bye from B");
    }
}

public class Day10_Inhertiance1 {
    public static void main(String[] args) {

        B objB = new B();
        objB.greet();
        objB.greet2();

        A objA = new A();
        objA.greet();
    }
}
