package Class_Assignment;

import org.openqa.selenium.By;

import Class_Practice.BaseFunctions;

public class A_12_RedBus extends BaseFunctions{

	public static void main(String[] args) throws InterruptedException {
		
		lunchBrowser("Chrome");
		lunchURL("https://www.redbus.in/");
		
		//From Field
		driver.findElement(By.id("srcinput")).sendKeys("kri");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("div[aria-label^='Krishnagiri ']")).click();
		
		//To Field
		driver.findElement(By.id("destinput")).sendKeys("Chen");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("div[aria-label='Koyambedu, Chennai']")).click();
		
		Thread.sleep(2000);
		//Calender
		driver.findElement(By.cssSelector("div[aria-label^='Select Date of Journey']")).click();
		
		//driver.findElement(By.cssSelector("div[aria-label^=Next month']")).click();
		driver.findElement(By.xpath("//span[text()='28']")).click();
		Thread.sleep(2000);

		
		//Search Bus
		driver.findElement(By.cssSelector("button[aria-label='Search buses']")).click();
		Thread.sleep(6000);
		
		String busname = driver.findElement(By.xpath("//*[@id=\"37317468\"]/div[1]/div[3]/div/div[1]/div")).getText();
		System.out.println("Bus Name Is:"+busname);
	
	}
}
