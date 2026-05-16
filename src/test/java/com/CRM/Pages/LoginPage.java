package com.CRM.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	
	By email = By.id("email-id");
	By password = By.id("password");
	By submit = By.id("submit-id");
	
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void UserLogin(String em , String pwd) {
		
		driver.findElement(email).sendKeys(em);
		driver.findElement(password).sendKeys(pwd);
		driver.findElement(submit).click();
	}

	
}
