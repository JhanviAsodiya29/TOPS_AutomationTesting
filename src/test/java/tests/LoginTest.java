package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{
	
	
	LoginPage page;
  @Test
  public void f() {
	  page = new LoginPage(driver);
	  page.login("9586717560", "9586717560");
  
  }
}
