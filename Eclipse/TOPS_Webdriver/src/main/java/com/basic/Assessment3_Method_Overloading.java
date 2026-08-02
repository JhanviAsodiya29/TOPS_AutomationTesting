package com.basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assessment3_Method_Overloading {

    public static void login(String username, String password) {

        System.out.println("Login using Username and Password");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");

        driver.findElement(By.name("email")).sendKeys(username);
        driver.findElement(By.name("pass")).sendKeys(password);

        driver.quit();
    }

    public static void login(String username, String password, int otp) {

        System.out.println("Login using Username, Password and OTP");
        System.out.println("OTP: " + otp);

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");

        driver.findElement(By.name("email")).sendKeys(username);
        driver.findElement(By.name("pass")).sendKeys(password);

        driver.quit();
    }

    public static void login(long phoneNumber, String password) {

        System.out.println("Login using Phone Number and Password");
        System.out.println("Phone: " + phoneNumber);

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");

        driver.findElement(By.name("email")).sendKeys(String.valueOf(phoneNumber));
        driver.findElement(By.name("pass")).sendKeys(password);

        driver.quit();
    }

    public static void main(String[] args) {

        login("jhanvi@gmail.com", "Jhanvi@123");

        login("jhanvi@gmail.com", "Jhanvi@123", 1234);

        login(9876543210L, "Jhanvi@123");
    }
}