package Class_Assignment;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import Class_Practice.BaseFunctions;

public class A_17_Handling_Mail_Alert extends BaseFunctions {
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://mail.rediff.com/cgi-bin/login.cgi");
		
		Alert alt;
		
		//driver.findElement(By.className("email-domain")).sendKeys("haritharaniv2026");
		//driver.findElement(By.className("toggle-password")).sendKeys("Hari@123");
		driver.findElement(By.className("signin-btn")).click();
		sleep();
		alt = driver.switchTo().alert();
		System.out.println("Get Alert Message:"+alt.getText());
		alt.accept();
		
		
		driver.close();
	}

}
