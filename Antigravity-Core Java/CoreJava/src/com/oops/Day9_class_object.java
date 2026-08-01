package com.oops;

class person {
    String name, email;
    int age;

    void getDetails(String name1, String email1, int age1) {
        name = name1;
        email = email1;
        age = age1;

    }

    void display() {
        System.out.println(name + email + age);
    }
}

public class Day9_class_object {
    public static void main(String[] args) {
        person p1 = new person();
        p1.getDetails("Jhanvi", "jhanvi@gmail.com", 28);
        p1.display();
    }
}
