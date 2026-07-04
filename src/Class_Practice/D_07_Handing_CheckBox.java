package Class_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class D_07_Handing_CheckBox extends BaseFunctions {

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://register.rediff.com/register/register.php?FormName=user_details");
		
		//WebElement cb = driver.findElement(By.xpath("//input[starts-with(@name,'chk_altemail')]"));
		WebElement checkbox = driver.findElement(By.xpath("//input[@type='checkbox']"));
		System.out.println("Total Count Of CheckBox:"+checkbox.getSize());
		System.out.println("*************Before Click******************");
		System.out.println("Displayed:"+checkbox.isDisplayed());
		System.out.println("Displayed:"+checkbox.isEnabled());
		System.out.println("Displayed:"+checkbox.isSelected());
		
		if(!checkbox.isSelected()) {
		checkbox.click();
		}
		System.out.println("*************After Click******************");
		System.out.println("Displayed:"+checkbox.isDisplayed());
		System.out.println("Displayed:"+checkbox.isEnabled());
		System.out.println("Displayed:"+checkbox.isSelected());
	
		sleep();
		driver.close();
	}
}
