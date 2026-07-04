package Class_Practice;

import org.openqa.selenium.By;

public class D_03_LocateByName extends BaseFunctions {
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		
		driver.findElement(By.name("txtCustomerID")).sendKeys("dfghjkl@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("bvcdfyuik");
		driver.findElement(By.name("Butsub")).click();
		
		sleep();
		driver.close();
	}

	
}
