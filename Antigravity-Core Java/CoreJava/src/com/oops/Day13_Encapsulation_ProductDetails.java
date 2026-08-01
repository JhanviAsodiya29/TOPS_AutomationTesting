package com.oops;

public class Day13_Encapsulation_ProductDetails {
    public static void main(String[] args) {

        Day13_Encapsulation_Product p1 = new Day13_Encapsulation_Product();
        p1.setPid(111);
        p1.setPname("TV");
        p1.setPrice(500);
        p1.setQty(2);
        System.out.println(p1.getPid() + " " + p1.getPname() + " " + p1.getPrice() + " " + p1.getQty());

    }
}
