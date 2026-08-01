package com.basic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day20_First_WebDriver_Program {
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		driver.manage().window().maximize();
		
		System.out.println("Before click on Download " + driver.getCurrentUrl());
		driver.findElement(By.linkText("Downloads")).click();
		System.out.println("After click on Download " + driver.getCurrentUrl() );
		
		driver.findElement(By.linkText("Documentation")).click();
		System.out.println("After click on Documentation" + driver.getCurrentUrl());
		
		driver.findElement(By.linkText("")).click();
		System.out.println("After click on Projects " + driver.getCurrentUrl());
		//driver.quit();
	}

}
