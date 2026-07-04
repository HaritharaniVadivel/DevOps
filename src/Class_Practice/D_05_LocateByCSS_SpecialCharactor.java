package Class_Practice;

import org.openqa.selenium.By;

public class D_05_LocateByCSS_SpecialCharactor extends BaseFunctions {
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://www.facebook.com/");
		
		driver.findElement(By.id("#_R_64qjbjb9pb6amH1_")).sendKeys("Haritharaniv2026@gmail.com");
		driver.findElement(By.id("#_R_66qjbjb9pb6amH1_")).sendKeys("Hari@123");
		
		sleep();
		driver.close();
		}
	

}
