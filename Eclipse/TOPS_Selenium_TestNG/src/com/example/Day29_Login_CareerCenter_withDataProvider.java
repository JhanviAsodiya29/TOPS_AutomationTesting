package com.example;

import org.testng.annotations.Test;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;



public class Day29_Login_CareerCenter_withDataProvider {
	WebDriver driver;


	
	@BeforeMethod
	public void OpenURL(){
		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://careercenter.tops-int.com/");
	}
	
	
	@Test(dataProvider = "dp")
  public void f(String Uname, String pass) {
		driver.findElement(By.id("mobile_number")).sendKeys(Uname);
		driver.findElement(By.id("password-input")).sendKeys(pass);
		driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[3]/button")).click();
	  
		String xpathUsernameString = "//*[@id=\"page-header-user-dropdown\"]/span/span/span[1]";
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(2000));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath(xpathUsernameString))));
		String usernameString = driver.findElement(By.xpath(xpathUsernameString)).getText();
		System.out.println(usernameString);
	  
  }

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { "9586717560", "9586717560" },
      new Object[] { "9876543210", "9876543210"},
    };
  }
}
