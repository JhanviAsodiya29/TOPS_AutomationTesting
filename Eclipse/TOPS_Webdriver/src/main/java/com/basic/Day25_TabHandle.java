package com.basic;

import java.awt.Window;
import java.awt.event.WindowStateListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day25_TabHandle {
public static void main(String[] args) {
	
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.google.com/");
	driver.switchTo().newWindow(WindowType.TAB);
	driver.get("https://www.amazon.in/");
	driver.switchTo().newWindow(WindowType.TAB);
	driver.get("https://www.flipkart.com");
	
	Set<String> windows = driver.getWindowHandles();
	Iterator<String> i = windows.iterator();
	
	while(i.hasNext()) {
		System.out.println(i.next());
	}
	
	ArrayList<String> lstArrayList = new ArrayList<String>(windows);
	driver.switchTo().window(lstArrayList.get(0));
	driver.close();
}
}
