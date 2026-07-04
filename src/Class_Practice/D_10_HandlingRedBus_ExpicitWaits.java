package Class_Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D_10_HandlingRedBus_ExpicitWaits extends BaseFunctions{
	public static void main(String[] args) {
	
	lunchBrowser("Chrome");
	lunchURL("https://www.redbus.in/");
	
	//From Field
	driver.findElement(By.id("srcinput")).sendKeys("kri");
	
	driver.findElement(By.cssSelector("div[aria-label^='Krishnagiri ']")).click();
	
	//To Field
	driver.findElement(By.id("destinput")).sendKeys("Chen");
	
	//ExplicitWaits
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[aria-label='Koyambedu, Chennai']"))).click();
	
	//driver.findElement(By.cssSelector("div[aria-label='Koyambedu, Chennai']")).click();
	
	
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
