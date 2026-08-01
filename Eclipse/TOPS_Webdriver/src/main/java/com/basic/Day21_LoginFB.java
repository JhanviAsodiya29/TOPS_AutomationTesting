package com.basic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day21_LoginFB {
public static void main(String[] args) {
	
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.findElement(By.name("email")).sendKeys("jhanvi@yopmail.com");
	driver.findElement(By.name("pass")).sendKeys("Jhanvi@123");
	
	String xpath = "//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div/div[1]/div/span/span";
	driver.findElement(By.xpath(xpath)).click();
}
}