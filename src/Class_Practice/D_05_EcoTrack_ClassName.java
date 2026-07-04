package Class_Practice;

import org.openqa.selenium.By;

public class D_05_EcoTrack_ClassName extends BaseFunctions{
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		
		driver.findElement(By.className("form-control")).sendKeys("Haritharaniv123@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("Helan@123");
		driver.findElement(By.id("Butsub")).click();
		
		sleep();
		driver.close();
		
	}

}
