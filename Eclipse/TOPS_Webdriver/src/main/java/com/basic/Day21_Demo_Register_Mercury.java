package com.basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Day21_Demo_Register_Mercury {
public static void main(String[] args) {
	
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://demo.guru99.com/selenium/newtours/");
	driver.findElement(By.linkText("REGISTER")).click();
	driver.findElement(By.name("firstName")).sendKeys("Jhanvi");
	driver.findElement(By.name("lastName")).sendKeys("Asodiya");
	driver.findElement(By.name("phone")).sendKeys("9876543210");
	driver.findElement(By.name("userName")).sendKeys("jhanvi@yopmail.com");
	driver.findElement(By.name("email")).sendKeys("jhanvi1234");
	driver.findElement(By.name("password")).sendKeys("Jhanvi@123");
	driver.findElement(By.name("confirmPassword")).sendKeys("Jhanvi@123");
	
	WebElement ele = driver.findElement(By.name("country"));
	Select selCountry = new Select(ele);
	//selCountry.selectByContainsVisibleText("EGYPT");
	//selCountry.selectByIndex(5);
	selCountry.selectByValue("AUSTRALIA");
	
	driver.findElement(By.name("submit")).click();
	
	String curURL = driver.getCurrentUrl();
	if (curURL.contains("https://demo.guru99.com/selenium/newtours/register_sucess.php"))
	{
		System.out.println("Registration successfully");
	}
	else {
		System.out.println("Not Registered");
	}
	}
	 
}
