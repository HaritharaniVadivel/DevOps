package Class_Assignment;

import org.openqa.selenium.By;

import Class_Practice.BaseFunctions;

public class A_01_UsingName_Locator extends BaseFunctions{

	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		driver.findElement(By.name("txtCustomerID")).sendKeys("haritharaniv2026@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("Hari@123");
		driver.findElement(By.name("Butsub")).click();
		String Emesg = driver.findElement(By.id("lblMsg")).getText();
		System.out.println("Get Error Message:"+Emesg);
		sleep();
		driver.close();
	}
}
