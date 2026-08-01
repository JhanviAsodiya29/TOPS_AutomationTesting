package com.basics;

//Count number of odd and even numbers from array
//int num[] = {1,2,3,4}
//Even = 2
public class Day7_Task1Array {
    public static void main(String[] args) {

        int num[] = { 12, 43, 546, 765, 68, 87, 234, 233 };

        int even = 0;
        int odd = 0;

        for (int i = 0; i < num.length; i++) {
            if (num[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }

        }
        System.out.println("Even =" + even);
        System.out.println("Odd =" + odd);
    }
}
