package Class_Assignment;

import org.openqa.selenium.By;

import Class_Practice.BaseFunctions;

public class A_03_Using_ClassName_Locator extends BaseFunctions{
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://www.facebook.com");
		
		driver.findElement(By.name("email")).sendKeys("haritharaniv2026@gmail.com");
		driver.findElement(By.name("pass")).sendKeys("Hari@123");
		driver.findElement(By.xpath("//form[@id='login_form']/div/div[1]/div/div[3]/div/div/div/div[1]/div/span/span")).click();
	}

}
