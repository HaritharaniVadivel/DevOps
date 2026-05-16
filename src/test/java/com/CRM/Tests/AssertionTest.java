package com.CRM.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.CRM.Utility.BaseFunction;

public class AssertionTest extends BaseFunction{
  @Test(priority=1)
  public void HardAssertionTest() {
	  
	 String actual = driver.getTitle();
	String expect = "Customer Service";
	Assert.assertEquals(actual, expect,"Test Fail: String Are Not Equal");
	System.out.println("Hard Assertion TestCase Passed!");
	System.out.println("************************************************************");
	  SoftAssert s = new SoftAssert();
	  String expect2  = driver.getTitle();
		String actual2 = "server call";
		s.assertEquals(expect2 ,actual2 ,"Test Fail: String Are Not Equal");
		System.out.println("Soft Assertion TestCase Passed!");
  }
  
  @Test(priority=2)
  public void SoftAssertionTest() {
	  
	  SoftAssert soft = new SoftAssert();
	  String a = driver.getCurrentUrl();
	  String e = "https://automationplayground.com/crm/";
	  soft.assertEquals(a, e);
	  System.out.println("Current URL Is: "+a);
	 System.out.println("SoftAssertion Test Case Is Passed!");
	  
  }
}
