package TestNG;

import org.openqa.selenium.By;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Class_Practice.BaseFunctions;

public class D_13_4_LoginScenario extends BaseFunctions{

	
	@BeforeTest
	public void openBrowser() {
		lunchBrowser("Chrome");
		lunchURL("https://practicetestautomation.com/practice-test-login/");
	}
	
	@AfterTest
	public void closeBrowser() {
		quite();
	}
	
	@Test(priority=1)
	public void loginwithDatas() {
		
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();
		
		String gettext = driver.findElement(By.xpath("//div[@id='loop-container']/div/article/div[2]/p[1]/"
				+ "strong")).getText();
		System.out.println("Get Text:"+gettext);
		driver.findElement(By.xpath("//div[@id='loop-container']/div/article/div[2]/div/div/div/a")).click();
	}
	
	//div[@id='error']
	@Test(priority=2)
	public void loginwithInvalidDatas() { 
	driver.findElement(By.id("username")).sendKeys("student");
	driver.findElement(By.id("password")).sendKeys("Password1123");
	driver.findElement(By.id("submit")).click();
	
	String errortext = driver.findElement(By.xpath("//section[@id='main-container']/section/div[2]")).getText();
	System.out.println("Get Error Text:"+errortext);
}
}