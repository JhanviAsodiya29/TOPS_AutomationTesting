package com.oops;

abstract class shapee {
    abstract int calculateAreaa();

}

class squaree extends shapee {
    int side;

    squaree(int s) {
        side = s;
    }

    @Override
    int calculateAreaa() {
        return side * side;
    }
}

public class Day12_Abstract2 {
    public static void main(String[] args) {
        squaree sq = new squaree(22);
        System.out.println(sq.calculateAreaa());
    }

}
