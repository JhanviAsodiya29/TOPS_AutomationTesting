package com.basic;

class InvalidLoginException extends Exception {

    public InvalidLoginException(String message) {
        super(message);
    }
}

public class Assessment4_Exception_Handling {

    public static void login(String username, String password)
            throws InvalidLoginException {

        String validUsername = "jhanvi@gmail.com";
        String validPassword = "Jhanvi123";

        if (!username.equals(validUsername) || !password.equals(validPassword)) {

            throw new InvalidLoginException("Invalid username or password");
        }

        System.out.println("Login Successful");
    }

    public static void main(String[] args) {

        try {
            login("jhanvi@gmail.com", "Jhanvi123");
        	} 
        
        catch (InvalidLoginException e) {
            System.out.println("Login Failed: " + e.getMessage());
        }

    
    }
}