package com.oops;

class people {
    String name, email;
    int age;

    people(String name1, String email1, int age1) {
        name = name1;
        email = email1;
        age = age1;

    }

    void display() {
        System.out.println(name + email + age);
    }

}

public class Day10_ConstructorOfDay9Program {
    public static void main(String[] args) {

        people p1 = new people("Jhanvi", "jhanvi@gmail.com", 20);
        people p2 = new people("Niraj", "niraj@gmail.com", 21);
        people p3 = new people("Nikhil", "nikhil@gmail.com", 22);
        p1.display();
        p2.display();
        p3.display();

    }

}
