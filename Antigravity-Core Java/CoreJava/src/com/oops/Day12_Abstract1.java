package com.oops;

abstract class X {
    abstract void greet();
}

class Y extends X {
    @Override
    void greet() {
        System.out.println("Jhanviiiii");
    }
}

public class Day12_Abstract1 {
    public static void main(String[] args) {
        Y obj = new Y();
        obj.greet();
    }
}
