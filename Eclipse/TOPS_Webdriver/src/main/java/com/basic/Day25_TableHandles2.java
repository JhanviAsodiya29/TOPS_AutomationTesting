package com.basic;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day25_TableHandles2 {
public static void main(String[] args) {
	
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	
	String xpathForRows = "//*[@id=\"HTML1\"]/div[1]/table/tbody/tr";
	List<WebElement> elements = driver.findElements(By.xpath(xpathForRows));
	System.out.println(elements.size());
	
	
	//*[@id="HTML1"]/div[1]/table/tbody/tr[1]/th[1]
	for(int i=2; i<=elements.size(); i++) {
		String xpathforBookName = "//*[@id=\'HTML1\']/div[1]/table/tbody/tr["+i+"]"+"/td[1]";
		WebElement eleBookName = driver.findElement(By.xpath(xpathforBookName));
		String xpathforAuhtor = "//*[@id=\'HTML1\']/div[1]/table/tbody/tr["+i+"]"+"/td[2]";
		WebElement eleAuthor = driver.findElement(By.xpath(xpathforAuhtor));
		String xpathforSubject = "//*[@id=\'HTML1\']/div[1]/table/tbody/tr["+i+"]"+"/td[3]";
		WebElement eleSubject = driver.findElement(By.xpath(xpathforSubject));
		String xpathforPrice = "//*[@id=\'HTML1\']/div[1]/table/tbody/tr["+i+"]"+"/td[4]";
		WebElement elePrice = driver.findElement(By.xpath(xpathforPrice));
		
		System.out.println(eleBookName.getText()+ "\t" + eleAuthor.getText()+ "\t" + eleSubject.getText() + "\t" + elePrice.getText());

	}
}
}
