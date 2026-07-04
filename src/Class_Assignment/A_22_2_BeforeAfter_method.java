package Class_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Class_Practice.BaseFunctions;

public class A_22_2_BeforeAfter_method extends BaseFunctions{


	@BeforeMethod
	public void openBrowser() {
		lunchBrowser("Chrome");
	}

	@AfterMethod
	public void closeBrowser() {
		quite();
	}

	@Test(priority=1)
	public void openfacebook() {
		lunchURL("https://www.facebook.com");
		driver.findElement(By.name("email")).sendKeys("haritharaniv2026@gmail.com");
		driver.findElement(By.name("pass")).sendKeys("Hari@1223");
		driver.findElement(By.xpath("//form[@id='login_form']/div/div[1]/div/div[3]/div/div/div/div[1]/div/span/span")).click();
		sleep();
		String emeg = driver.findElement(By.xpath("//*[@id=\"_R_1h6kqsqppb6am_\"]/div/div[2]/span/span")).getText();
		System.out.println("GetMessage:"+emeg);
	}

	@Test(priority=2)
	public void opengoogle() {
		lunchURL("https://www.google.co.in");
		driver.findElement(By.name("q")).sendKeys("TestNG in Selenium");
		sleep();
		List<WebElement> suggestions = driver.findElements(By.xpath("//div[@role='presentation']/div/div/ul/li/div/div[2]/div[1]/div[1]/span"));
		System.out.println("Total No.Of Suggestion:"+suggestions.size());
																    
		for(int i=0 ; i<suggestions.size() ; i++) {
			
				System.out.println("Name Of Suggestions:"+suggestions.get(i).getText());
			}
		driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
	}
	
//	@Test
//	public void openmyntra() {
//		lunchURL("https://www.myntra.com/");
//	}
}

