package com.CRM.Tests;

import org.testng.annotations.Test;

import com.CRM.Pages.HomePage;
import com.CRM.Pages.LoginPage;
import com.CRM.Utility.BaseFunction;

public class LoginPageTest extends BaseFunction{
	
	HomePage hp;
	LoginPage lp;
	
	
	@Test(priority=1)
	public void UserSignUp() {
		hp = new HomePage(driver);
		hp.getURL();
		hp.gettitle();
		
		hp.clicksingin();
	}
	
	@Test(priority=2)
	public void UserLogin() {
		lp = new LoginPage(driver);
		lp.UserLogin("haritha2021@gmail.com","Hari@123");
		
	}
}