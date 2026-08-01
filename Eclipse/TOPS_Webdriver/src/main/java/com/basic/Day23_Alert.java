package com.basic;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Day23_Alert {
	public static void main(String[] args) {

		FirefoxDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();

		driver.get("https://demo.automationtesting.in/Alerts.html");

		
		//driver.findElement(By.id("OKTab")).click(); 
		//Alert altAlert = driver.switchTo().alert(); altAlert.accept();
		
		driver.findElement(By.linkText("Alert with OK & Cancel")).click();
		driver.findElement(By.id("CancelTab")).click(); 
		Alert altAlert2 = driver.switchTo().alert(); altAlert2.dismiss();
		
		
		driver.findElement(By.linkText("Alert with Textbox ")).click();
		driver.findElement(By.id("Textbox")).click();
		Alert altalert3 = driver.switchTo().alert();
		altalert3.sendKeys("Hey");
		
		
		
	}
}
