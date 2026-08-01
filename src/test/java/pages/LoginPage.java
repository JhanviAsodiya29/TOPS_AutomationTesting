package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import net.bytebuddy.asm.Advice.This;

public class LoginPage {

WebDriver driver;	
	
public LoginPage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	
	this.driver = driver;
	PageFactory.initElements(driver, this);
	
}	
@FindBy(id="mobile_number")
WebElement elemobilenumberElement;

@FindBy (id="password-input")
WebElement elepasswordElement;

@FindBy(xpath = "//*[@id=\"loginForm\"]/div[3]/button")
WebElement eleButtonElement;


@FindBy(id ="mobile_number")
WebElement eleforgetpasswordElement;

@FindBy(xpath = "//*[@id=\"forgotForm\"]/div[2]/button")
WebElement eleButtonElement2;

public void login(String uname, String password)
{
	elemobilenumberElement.sendKeys(uname);
	elepasswordElement.sendKeys(password);
	eleButtonElement.click();
}

public void forgetpassword(String mobilenumber)
{
	eleforgetpasswordElement.sendKeys(mobilenumber);
	eleButtonElement2.click();
}

	}


