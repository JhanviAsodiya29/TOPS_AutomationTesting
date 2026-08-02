package com.basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assesment2_Multi_User_Testing_Arrays_Collections {

    public static void main(String[] args) {

        String[][] users = {
            {"jhanvi@gmail.com", "jhanvi123"},
            {"niraj@gmail.com", "niraj123"},
            {"keyur@gmail.com", "keyur123"}
        };

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        for (String[] user : users) {

            String Mobile_Number = user[0];
            String password = user[1];

            driver.get("https://www.facebook.com/");

            driver.findElement(By.name("email")).sendKeys(Mobile_Number);
            driver.findElement(By.name("pass")).sendKeys(password);

            String xpath = "//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div/div[1]/div/span/span";

            driver.findElement(By.xpath(xpath)).click();
        }

        driver.quit();
    }
}