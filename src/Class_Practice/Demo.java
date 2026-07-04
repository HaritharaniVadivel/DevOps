package Class_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Demo extends BaseFunctions {

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password1123");
		driver.findElement(By.id("submit")).click();
		
		WebElement errortext = driver.findElement(By.xpath("//div[@id='overflow-container']/div/section/"
				+ "section/div[2]"));
		System.out.println("Get Error Text:"+errortext.getText());
	}
}
