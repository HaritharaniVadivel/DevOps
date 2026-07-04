package Class_Practice;

import org.openqa.selenium.By;

public class D_06_Relative_Xpath extends BaseFunctions{

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://autotestacademy.com/#/auth");
		
		//UserName Using Relative Xpath
		driver.findElement(By.xpath("")).sendKeys("haritharaniv2026@gmail.com");
		
		//PassWord Using Relative Xpath
		driver.findElement(By.xpath("")).sendKeys("Hari@123");
		
		//LoginButton Using Relative Xpath
		driver.findElement(By.xpath("")).click();
		
		//Fetching Error Message
		String errormessage = driver.findElement(By.xpath("")).getText();
		System.out.println("Error Message Is:"+errormessage);
		
		if(errormessage.contains("Invalid")) {
			System.out.println("TestCase Is Fail");
		}
		else {
			System.out.println("TestCase Is Pass");
		}
		driver.close();
	}
}
