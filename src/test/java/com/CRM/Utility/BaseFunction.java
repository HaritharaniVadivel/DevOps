package com.CRM.Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;



public class BaseFunction {
	public WebDriver driver;
  @BeforeTest
  public void setup() {
  
	  	driver = new ChromeDriver();
	  	driver.manage().window().maximize();
	  	driver.get("https://automationplayground.com/crm/");
	  	
  }
  
  @AfterTest
  public void teardown() {
	  driver.quit();
  }
}
