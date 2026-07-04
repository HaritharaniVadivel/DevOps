package Class_Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Class_Practice.BaseFunctions;

public class A_16_Attaced_Hidden_Visible extends BaseFunctions {
	
	public static void main(String[] args) {
		lunchBrowser("Chrome");
		
		lunchURL("https://seleniumpractise.blogspot.com/?utm_source=chatgpt.com");
		//sleep();
		WebElement show = driver.findElement(By.xpath("//button[@id='btnShow']"));
		//driver.findElement(By.id("btnShow")).click();
		//Explicit Waits
		
		//Attaced Button
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[id='btnAttach']"))).click();
		wait.until(ExpectedConditions.textToBe(By.xpath("//span[@id='state']"), "State: attached (hidden)"));
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		js.executeScript("arguments[0].click();" , show);
		
		//Visible Button
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(50));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[id='btnShow']"))).click();
		//wait.until(ExpectedConditions.textToBe(By.xpath("//span[@id='state']"), "State: visible"));
		//System.out.println(driver.findElement(By.xpath("//span[@id='state']")).getText());
		
	String msg = driver.findElement(By.xpath("//div[@class='row']/span")).getText();
	System.out.println(msg);
	
	quite();
	}

}
