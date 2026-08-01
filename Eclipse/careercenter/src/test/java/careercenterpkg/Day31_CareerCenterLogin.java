package careercenterpkg;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import careercenter.ExcelUtil;
import careercenter.ExcelUtil_WholeFile;

public class Day31_CareerCenterLogin {
	WebDriver driver;
	@BeforeMethod
	public void OpenURL(){
		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://careercenter.tops-int.com/");
	}
	

    @AfterMethod
    public void quitBrowser() {
        driver.quit();
    }
	@Test(dataProvider = "dp")
	  public void f(String Uname, String pass) {
			driver.findElement(By.id("mobile_number")).sendKeys(Uname);
			driver.findElement(By.id("password-input")).sendKeys(pass);
			driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[3]/button")).click();
		  
			String xpathUsernameString = "//*[@id=\"page-header-user-dropdown\"]/span/span/span[1]";
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpathUsernameString)));			
			String usernameString = driver.findElement(By.xpath(xpathUsernameString)).getText();
			System.out.println(usernameString);
		  
	  }
	
	@DataProvider
	 public Object[][] dp() throws IOException {
		String data[][];
	   data= ExcelUtil_WholeFile.readExcel("C:\\Users\\JHANVI\\Documents\\CareerCenterData.xlsx", "Sheet1");
	   return data;
	}
	

}

