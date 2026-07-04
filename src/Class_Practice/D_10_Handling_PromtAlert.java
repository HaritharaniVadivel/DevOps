package Class_Practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

public class D_10_Handling_PromtAlert extends BaseFunctions {
	
public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://demoqa.com/");

		//Alert is an Selenium Interface
		Alert alt;
		driver.findElement(By.xpath("//div[@id='root']/div/div/div[2]/div/a[3]")).click();
		sleep();
		driver.findElement(By.xpath("//div[@class='body-height']/div/div/div[1]/div/div/div[3]/div/ul/li[2]/a")).click();
		
		driver.findElement(By.id("promtButton")).click();
		alt = driver.switchTo().alert();
		System.out.println("Get Alert Message:"+alt.getText());
		alt.sendKeys("Haritharani");
		alt.accept();
		System.out.println(driver.findElement(By.id("promptResult")).getText());
}
}