package Class_Practice;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
//import org.openqa.selenium.support.ui.WebDriverWait;

//Very Rare to Use This Concept In Automation Fields---FluentWait time is user customized interval polling time no default polling time
public class D_10_HandlingRedBus_FluentWaits extends BaseFunctions {

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		
		/*
		 // PageLoadTimeout Waits Is Specifically Used For Get Function Not FindElement Functions
		 driver.manage().timeout.pageloadtimeout(Duration.ofsections(30));
		 */
		lunchURL("https://www.redbus.in/");	//Get Function Defaultly Having #0 sec's to load the page
		
		//From Field
		driver.findElement(By.id("srcinput")).sendKeys("kri");
		
		driver.findElement(By.cssSelector("div[aria-label^='Krishnagiri ']")).click();
		
		//To Field
		driver.findElement(By.id("destinput")).sendKeys("Chen");
		
		//FluentWaits
		FluentWait<WebDriver> fwait = new FluentWait<WebDriver>(driver);
		fwait.withTimeout(Duration.ofSeconds(10)).ignoring(NoSuchElementException.class)
		.ignoring(StaleElementReferenceException.class).pollingEvery(Duration.ofSeconds(2))
		.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[aria-label='Koyambedu, Chennai']"))).click();
		
		driver.findElement(By.cssSelector("div[aria-label='Koyambedu, Chennai']")).click();
		
		
		//Calender
		driver.findElement(By.cssSelector("div[aria-label^='Select Date of Journey']")).click();
		
		//driver.findElement(By.cssSelector("div[aria-label^=Next month']")).click();
		driver.findElement(By.xpath("//span[text()='28']")).click();
		

		
		//Search Bus
		driver.findElement(By.cssSelector("button[aria-label='Search buses']")).click();
		
		
		String busname = driver.findElement(By.xpath("//*[@id=\"37317468\"]/div[1]/div[3]/div/div[1]/div")).getText();
		System.out.println("Bus Name Is:"+busname);

		
		driver.close();
	}

}
