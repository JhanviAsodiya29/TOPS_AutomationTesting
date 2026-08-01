package com.oops;

class bank {
    private int balance;
    int accNo;
    String Name;

    public bank(int accNo, String Name, int balance) {
        this.accNo = accNo;
        this.Name = Name;
        this.balance = balance;
    }

    public void dispayDetails() {
        System.out.println(accNo + " " + Name + " " + balance);
    }

    public int getBalance() {
        return balance;
    }

    public void deposite(int amount) {
        this.balance += amount;
    }

    public void withdraw(int amount) {
        this.balance -= amount;
    }
}

public class Day13_EncapsulationBankMain {
    public static void main(String[] args) {

        bank b1 = new bank(100, "Jhanvi", 2000);
        b1.deposite(2000);
        System.out.println(b1.getBalance());
        b1.withdraw(1000);
        System.out.println(b1.getBalance());

    }

}
