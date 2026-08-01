package com.Collections;

import java.util.ArrayList;
import java.util.Iterator;

public class CollectionOfList {
    public static void main(String[] args) {
        ArrayList list = new ArrayList<>();
        list.add(1);
        list.add("Jhanvi");
        list.add(15.5f);
        list.add(true);

        System.out.println(list);

        // Shopping list
        ArrayList<String> shopping = new ArrayList<>();
        shopping.add("Apple");
        shopping.add("Orange");
        shopping.add("Milk");
        shopping.add("Bread");
        shopping.add("Eggs");

        System.out.println(shopping);

        Iterator i = shopping.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }

    }
}
