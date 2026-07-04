package Class_Practice;

import org.openqa.selenium.By;

public class D_06_Absolute_xpath extends BaseFunctions{

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://google.co.in");
		
		//Serach Feild Using Absolute Xpath
		driver.findElement(By.xpath("")).sendKeys("Selenium");
		
	}
}
