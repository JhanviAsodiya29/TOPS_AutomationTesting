package com.oops;

class user {
    String name, email;
    int age;

    user(String name1, String email1, int age1)

    {
        name = name1;
        email = email1;
        age = age1;
    }

    void display() {
        System.out.println(name + email + age);
    }

}

class rysun extends user {
    int salary, eid;

    rysun(String name1, String email1, int age1, int salary1, int eid1) {
        super(name1, email1, age1);
        salary = salary1;
        eid = eid1;
    }

    void displayrysun() {
        System.out.println(name + " \t" + email + "\t" + age + "\t" + salary + "\t" + eid);
    }
}

public class Day10_Inheritance2 {
    public static void main(String[] args) {
        rysun r1 = new rysun("Jhanvi", "jhanvi@gmail.com", 20, 20000, 10);
        r1.displayrysun();
    }
}
