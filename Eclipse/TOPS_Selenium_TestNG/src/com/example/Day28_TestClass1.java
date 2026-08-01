package com.example;

import org.testng.annotations.Test;

public class Day28_TestClass1 {
  @Test
  public void f() throws InterruptedException {
	  System.out.println("In a test class 1 " + Thread.currentThread().getName());
	  Thread.sleep(3000);
  }
  
  @Test
  public void f1() throws InterruptedException {
	  System.out.println("In a test class 2 " + Thread.currentThread().getName());
	  Thread.sleep(3000);
  }
}
