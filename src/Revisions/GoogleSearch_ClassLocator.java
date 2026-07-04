package Revisions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class GoogleSearch_ClassLocator extends Basefunction{

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchUrl("https://www.google.com");
		
		driver.findElement(By.className("gLFyf")).sendKeys("IPL in 2026");
		driver.findElement(By.className("gLFyf")).sendKeys(Keys.ENTER);
		
		sleep();
		driver.close();
	}
}
