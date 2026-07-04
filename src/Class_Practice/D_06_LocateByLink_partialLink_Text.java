package Class_Practice;

import org.openqa.selenium.By;

public class D_06_LocateByLink_partialLink_Text extends BaseFunctions{
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://google.co.in");
		
		//Link Text
		driver.findElement(By.linkText("Gmail")).click();
		
		//Partial Link Text
		driver.findElement(By.partialLinkText("ab")).click();
		
		driver.close();
	
	}

}
