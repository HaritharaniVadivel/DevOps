package Class_Assignment;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Class_Practice.BaseFunctions;

public class A_18_HandlingAlert_ExplicitWaits extends BaseFunctions{
	
	public static void main(String[] args) throws InterruptedException {
		
		lunchBrowser("Chrome");
		lunchURL("https://demoqa.com/alerts");
		
		Alert alt;
		//ExplicitWaits
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(50));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[id='timerAlertButton']"))).click();
		Thread.sleep(8000);
		
		alt = driver.switchTo().alert();
	
		System.out.println("Get Alert Message:"+alt.getText());
		alt.accept();
		
		driver.close();
	
	
	}

}
