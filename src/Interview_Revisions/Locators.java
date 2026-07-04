package Interview_Revisions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://bstackdemo.com/");
		driver.manage().window().maximize();
		
		//Singin Button
		driver.findElement(By.id("signin")).click();
		//Get the Page URL
		String Pageurl = driver.getCurrentUrl();
		System.out.println("Current Page URL IS: "+Pageurl);
		
		Thread.sleep(2000);
		//UserName Field Using Id Locator
		driver.findElement(By.className("css-1wa3eu0-placeholder")).click();
		driver.findElement(By.id("react-select-2-option-0-1")).click();
	
		//Password Field Uding Xpath Locator
		driver.findElement(By.xpath("//div[@id='password']/div/div[1]")).click();
		driver.findElement(By.id("react-select-3-option-0-0")).click();
		
		//Login Button using Id Locator
		driver.findElement(By.id("login-btn")).click();
		
		//Logout 
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Logout']")).click();
		driver.quit();
		
	
	
	
	
	}
}
