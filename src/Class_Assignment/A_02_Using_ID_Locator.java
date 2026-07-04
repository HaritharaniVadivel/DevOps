package Class_Assignment;

import org.openqa.selenium.By;

import Class_Practice.BaseFunctions;

public class A_02_Using_ID_Locator extends BaseFunctions{

	
	public static void main(String[] args) {
		lunchBrowser("Chrome");
		lunchURL("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		driver.findElement(By.id("txtCustomerID")).sendKeys("haritharaniv2026@gmail.com");
		driver.findElement(By.id("txtPassword")).sendKeys("Hari@123");
		driver.findElement(By.id("Butsub")).click();
		//String emesg = driver.findElement(By.xpath("//span[@id='lblMsg']")).getText();
		//System.out.println("Get Error Message:"+emesg);
		String emesg = driver.findElement(By.cssSelector("span[id='lblMsg']")).getText();
		System.out.println("Get The Error Message: "+emesg);
		quite();
	}
}
