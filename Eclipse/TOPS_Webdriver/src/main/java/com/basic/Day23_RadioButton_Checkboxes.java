package com.basic;

import java.nio.channels.SelectableChannel;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Day23_RadioButton_Checkboxes {
public static void main(String[] args) {
	
	Scanner scanner = new Scanner(System.in);
	System.out.println("Select a Gender");
	String gender = scanner.next();
	System.out.println("Select a Langauge");
	String language = scanner.next();
	
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Register.html");
	
	driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[1]/input")).sendKeys("Jhanvi");
	driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[2]/input")).sendKeys("Asodiya");
	driver.findElement(By.xpath("//*[@id=\"eid\"]/input")).sendKeys("jhanvi@yopmail.com");
	driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[4]/div/input")).sendKeys("1234567890");
	
	//Radio button
	List <WebElement> lst = driver.findElements(By.name("radiooptions"));
	System.out.println("Total radio buttons " + lst.size());
	
	for (WebElement ele : lst) {
		if(ele.getAttribute("value").equals(gender))
		
				{
					ele.click();
					break;
				}
	}
	//Checkboxes
	driver.findElement(By.id("checkbox1")).click();
	driver.findElement(By.id("checkbox2")).click();
	driver.findElement(By.id("checkbox3")).click();
	
	//Language Dropdown
	List<WebElement> eleLang = driver.findElements(By.id("msdd"));
	
	for(WebElement ele1 : eleLang) {
		if (ele1.getText().equals(language)) 

		{
			
			ele1.click();
			//break;
		}
		
	}
	
	
}
}
