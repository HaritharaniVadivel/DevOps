package Class_Practice;

import java.time.Duration;

import org.openqa.selenium.By;

public class D_10_HandlingRedBus_ImplicitWaits extends BaseFunctions {
	
public static void main(String[] args)  {
		
		lunchBrowser("Chrome");
		
		//Implicit Waits Only
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		lunchURL("https://www.redbus.in/");
		
		//From Field
		driver.findElement(By.id("srcinput")).sendKeys("kri");
		
		driver.findElement(By.cssSelector("div[aria-label^='Krishnagiri ']")).click();
		
		//To Field
		driver.findElement(By.id("destinput")).sendKeys("Chen");
		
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
