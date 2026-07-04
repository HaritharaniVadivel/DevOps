package Class_Practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

public class D_10_Handling_Alert extends BaseFunctions{
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://demoqa.com/");
		
		//Alert is an Selenium Interface
		Alert alt;
		driver.findElement(By.xpath("//div[@id='root']/div/div/div[2]/div/a[3]")).click();
		sleep();
		driver.findElement(By.xpath("//div[@class='body-height']/div/div/div[1]/div/div/div[3]/div/ul/li[2]/a")).click();
		driver.findElement(By.id("alertButton")).click();
		
		alt = driver.switchTo().alert();	//Here Telling Selenium now interact with alert
		//Fetching Message from alert
		System.out.println("Get Message:"+alt.getText());
		sleep();
		alt.accept();
		
		driver.switchTo().defaultContent();	//This Mwthod revert the control back to driver
		
		System.out.println("Alert Accepted");
		
		
	}

}
