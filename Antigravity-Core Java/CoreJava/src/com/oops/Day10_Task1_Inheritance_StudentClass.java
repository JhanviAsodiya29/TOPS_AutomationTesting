package com.oops;

class main {
    String name, email;
    int age;

    main(String name1, String email1, int age1) {
        name = name1;
        email = email1;
        age = age1;

    }

    void display() {
        System.out.println(name + email + age);
    }
}

class students extends main {
    int rollno, marks;
    String Stream;

    students(String name1, String email1, int age1, int rollno1, int marks1, String Stream1) {
        super(name1, email1, age1);
        rollno = rollno1;
        marks = marks1;
        Stream = Stream1;
    }

    void displaystudents() {
        System.out.println(name + "\t" + email + "\t" + age + "\t" + rollno + "\t" + marks + "\t" + Stream);
    }
}

public class Day10_Task1_Inheritance_StudentClass {
    public static void main(String[] args) {
        students s1 = new students("Jhanvi", "jhanvi@gmail.com", 20, 10, 80, "IT");
        s1.displaystudents();
    }
}
