package LMS_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class A_1_NaviateToWebSite {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com");
		
		driver.findElement(By.xpath("//body/div/div/div/div[2]/div/a[3]")).click();
		
		Thread.sleep(4000);
		driver.close();
	}
}
