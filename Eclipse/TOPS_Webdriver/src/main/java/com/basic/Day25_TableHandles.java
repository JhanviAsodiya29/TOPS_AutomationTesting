package com.basic;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day25_TableHandles {
public static void main(String[] args) {
	
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	
	String xpathForRows = "//*[@id=\"HTML1\"]/div[1]/table/tbody/tr";
	List<WebElement> elements = driver.findElements(By.xpath(xpathForRows));
	System.out.println(elements.size());
	
	
	//*[@id="HTML1"]/div[1]/table/tbody/tr[1]/th[1]
	for(int i=2; i<=elements.size(); i++) {
		for(int j=2; j<=4; j++) {
			String xpathString = "//*[@id=\"HTML1\"]/div[1]/table/tbody/tr["+i+"]/td["+j+"]";
			WebElement element = driver.findElement(By.xpath(xpathString));
			System.out.print(element.getText() + "\t");
		}
		System.out.println();
	}
	
}
}
