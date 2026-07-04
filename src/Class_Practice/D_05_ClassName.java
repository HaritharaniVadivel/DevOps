package Class_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class D_05_ClassName extends BaseFunctions {
	
	public static void main(String[] args) throws InterruptedException {
		
		lunchBrowser("Chrome");
		driver.get("https://google.co.in");
		
		//Search Feild Using ClassName Locator
		driver.findElement(By.className("gLFyf")).sendKeys("Selenium");
		driver.findElement(By.className("gLFyf")).sendKeys(Keys.ENTER);
		
		Thread.sleep(4000);
		driver.close();
	
	}

}
