package Class_Practice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;

public class D_10_AlertUsingExplicitWaits extends BaseFunctions{
	
public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://demoqa.com/");

		//Alert is an Selenium Interface
		Alert alt;
		driver.findElement(By.xpath("//div[@id='root']/div/div/div[2]/div/a[3]")).click();
		sleep();
		driver.findElement(By.xpath("//div[@class='body-height']/div/div/div[1]/div/div/div[3]/div/ul/li[2]/a")).click();
		
		//Explicit Waits
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[id='timerAlertButton']"))).click();
		
		alt = driver.switchTo().alert();
		System.out.println("Alert Message:"+alt.getText());
		
		alt.accept();
		

}
}
