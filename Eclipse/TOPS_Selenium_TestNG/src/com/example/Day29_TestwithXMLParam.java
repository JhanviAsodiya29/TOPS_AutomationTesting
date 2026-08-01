package com.example;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day29_TestwithXMLParam {
	
  @Parameters("browser")
  @Test
  public void f(String browser) {
		System.out.println("Browser" + browser);
  }
}
