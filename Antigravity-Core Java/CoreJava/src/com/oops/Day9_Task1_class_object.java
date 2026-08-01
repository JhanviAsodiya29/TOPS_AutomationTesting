package com.oops;

class Employee {
    int eid, esalary;
    String ename;

    void getDetails(int eid1, int esalary1, String ename1) {
        eid = eid1;
        esalary = esalary1;
        ename = ename1;
    }

    void display() {
        System.out.println(eid + "\t" + esalary + "\t" + ename + "\t");
    }
}

public class Day9_Task1_class_object {
    public static void main(String[] args) {

        Employee e1 = new Employee();
        e1.getDetails(1, 65000, "Jhanvi");
        e1.display();
        Employee e2 = new Employee();
        e2.getDetails(2, 20000, "Niraj");
        e2.display();
        Employee e3 = new Employee();
        e3.getDetails(3, 45000, "Nikhil");
        e3.display();
        Employee e4 = new Employee();
        e4.getDetails(4, 30000, "Dhanush");
        e4.display();
    }
}
