package com.basic;

import java.util.Scanner;

public class Assesment1_Conditional_Login_Validation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Scanner scan = new Scanner(System.in);
	        System.out.println("Enter your UserName : ");
	        String uname = scan.next();

	        System.out.println("Enter your Password : ");
	        String password = scan.next();

	        if (uname.equals("admin") && password.equals("Admin123")) {
	            System.out.println("Login Successful");
	        } else {
	            System.out.println("Invalid Username or Password");
	        }
	}

}
