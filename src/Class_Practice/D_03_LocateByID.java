package Class_Practice;

import org.openqa.selenium.By;

public class D_03_LocateByID extends BaseFunctions {

	public static void main(String[] args) {
		lunchBrowser("Chrome");
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		
		driver.findElement(By.id("txtCustomerID")).sendKeys("haritharaniv2026@gmail.com");
		driver.findElement(By.id("txtPassword")).sendKeys("Hari@123");
		driver.findElement(By.id("Butsub")).click();
		
		sleep();
		driver.close();
	}
}
