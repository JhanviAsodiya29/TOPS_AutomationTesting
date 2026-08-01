package com.Collections;

import java.util.ArrayList;
import java.util.Scanner;

public class CollectionOfCityList {
    public static void main(String[] args) {
        // Create a city list and enter city name check wheather city is available or
        // not

        ArrayList<String> city = new ArrayList<>();
        city.add("Ahmedabad");
        city.add("Surat");
        city.add("Baroda");
        city.add("Rajkot");
        city.add("Bhavnagar");

        System.out.println(city);
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter city name");
        String search = scan.next();

        for (int i = 0; i < city.size(); i++) {
            if (search.equals(city.get(i))) {
                System.out.println("Available");
                break;
            }
        }
    }
}
