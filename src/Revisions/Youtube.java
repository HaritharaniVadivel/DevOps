package Revisions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Youtube {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.co.in");
		
		
	driver.findElement(By.cssSelector("textarea[class='gLFyf']")).sendKeys("Selenium");
	Thread.sleep(2000);
	List<WebElement> list = driver.findElements(By.xpath("//div[@role='presentation']/ul/li/div/div[2]/div[1]/div[1]/span"));
	System.out.println("Total number of list: "+list.size());

	for(int i=0;i<list.size();i++) {
		System.out.println(list.get(i).getText());
	}
	
	driver.findElement(By.cssSelector("textarea[class='gLFyf']")).sendKeys(Keys.ENTER);
	
	driver.close();
	}
}
