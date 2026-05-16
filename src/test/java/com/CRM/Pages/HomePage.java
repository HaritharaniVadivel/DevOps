package com.CRM.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HomePage {
	/*
	 It's a Encapsulation type ==> We have Private Data and public method
	 	1)Initialize driver
	 	2)Data Member(Locator)
	 	3)Method(Functionality to test)
	 */
	WebDriver driver;
	
	By singin = By.linkText("Sign In");
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void getURL() {
		
		String URL = driver.getCurrentUrl();
		System.out.println("To Get The Current URl: "+URL);
		Assert.assertEquals(URL, "https://automationplayground.com/crm/");
		System.out.println("GetCurrentURL TestCase Passed!");
		System.out.println("===================================================");
	}
	
	public void gettitle() {
		
		String title = driver.getTitle();
		System.out.println("Get The PageTitle: "+title);
		Assert.assertTrue(title.contains("Service"),"Test Fail: Title Not Matched!");
		System.out.println("GetTitle TestCase Passed!");
		System.out.println("===================================================");
	}
	public void clicksingin() {
		  driver.findElement(singin).click();
	}
}
