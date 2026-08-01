package com.example;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.concurrent.Delayed;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Day28_Test_Login_CareerCenter {
	WebDriver driver;
	
	  @Parameters("browser")

	
	@BeforeTest 
	public void openBrowser(String browser) 
	  {
		  if (browser.equals("firefox")) 
				driver = new FirefoxDriver();
				else if (browser.equals("chrome")) 
					driver = new ChromeDriver();
					else 
						driver = new InternetExplorerDriver();
						
					
		}
		
		  
//		driver.manage().window().maximize();

	
	
	/*
	 * @AfterTest public void quitBrowser() { driver.quit(); }
	 */
	
	@BeforeMethod
	public void enterURL() {
		driver.get("https://careercenter.tops-int.com/");
	}
	@Parameters ({"username","pass"})
	
	
	@Test
	public void user1(String uname, String password) {
		driver.findElement(By.id("mobile_number")).sendKeys(uname);
		driver.findElement(By.id("password-input")).sendKeys(password);
		driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[3]/button")).click();
		
		/*
		 * String expectedURL = "https://careercenter.tops-int.com/dashboard";
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 * wait.until(ExpectedConditions.urlContains("dashboard")); String actualURL =
		 * driver.getCurrentUrl(); Assert.assertEquals(expectedURL, actualURL,
		 * "Failed URl");
		 */
		
		String xpathUsernameString = "//*[@id=\"page-header-user-dropdown\"]/span/span/span[1]";
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(20));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath(xpathUsernameString))));
		String usernameString = driver.findElement(By.xpath(xpathUsernameString)).getText();
		System.out.println(usernameString);
		//Hard Assertion
		//Assert.assertEquals(usernameString, "Shikha Asodiya");
		
		SoftAssert as = new SoftAssert();
		as.assertEquals(usernameString, "Shikha Asodiya");
		System.out.println("After assertion");
	}

	
	
	/*
	 * @Test public void user2() {
	 * driver.findElement(By.id("mobile_number")).sendKeys("1234567890");
	 * driver.findElement(By.id("password-input")).sendKeys("1234567890");
	 * driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[3]/button")).click();
	 * }
	 */
	 
	
}
