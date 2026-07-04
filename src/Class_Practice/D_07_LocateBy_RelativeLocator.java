package Class_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.support.locators.RelativeLocator;

public class D_07_LocateBy_RelativeLocator extends BaseFunctions {

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://facebook.com");
		
		//Email Field Present Above The PassWord Field
		driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.name("pass"))).sendKeys("UserName");
		
		//PassWord Field Using Below RelativeLocator
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.name("email"))).sendKeys("PassWord");
		//driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.xpath("//form[@id='login_form']/div/div[1]/div/div[3]/div/div/div/div[1]/div/span/span"))).sendKeys("PassWord");
		
		//Login Button Field Using Below RelativeLocator
		driver.findElement(RelativeLocator.with(By.tagName("span")).below(By.name("pass"))).click();
		
		
		driver.close();
	}
}
