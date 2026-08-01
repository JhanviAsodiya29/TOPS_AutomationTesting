package com.example;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Day28_TestExample1 {
	@BeforeClass
	public void Bclass() {
		System.out.println("Before Class");
	}
	
	@AfterClass
	public void Aclass() {
		System.out.println("Aclass");
	}
	
	@BeforeSuite
	public void BSuite() {
		System.out.println("Before Suite");
	}
	
	@AfterSuite
	public void ASuite() {
		System.out.println("After Suite");
	}
	@BeforeTest
	public void Btest() {
		System.out.println("Before Test");
	}
	
	@AfterTest
	public void Atest() {
		System.out.println("After Test");
	}
	@BeforeMethod
	public void BMethod(){
		System.out.println("Beofre Method");
	}
	
	@AfterMethod
	public void AMethod() {
		System.out.println("After Method");
	}
  @Test(priority = 2)
  public void first() {
	  System.out.println("one ");
  }
  
  @Test (groups = {"smoke"})
  public void second()
  {
	  System.out.println("two");
  }
  @Test (groups = {"smoke"}, dependsOnMethods = {"second"})
  public void third ()
  {
	  System.out.println("three");
  }
  @Test(enabled = false)
  public void foruth() {
	  System.out.println("four");
  }
  @Test(groups = {"regression"}, dependsOnGroups = {"smoke"} )
  public void fifth() {
	  System.out.println("five");
  }
  @Test(invocationCount = 3 )
  public void sixth() {
	  System.out.println("six");
  }
}
