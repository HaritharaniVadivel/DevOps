package Class_Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class D_07_handling_Multiple_CheckBox extends BaseFunctions {

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://omayo.blogspot.com");
		
		List<WebElement> Checkbox = driver.findElements(By.cssSelector("input[type='checkbox'][name='accessories']"));
		System.out.println("Total No.Of CheckBox:"+Checkbox.size());
		
		WebElement checkbox = driver.findElement(By.cssSelector("input[type='checkbox'][name='accessories']"));
		System.out.println("*************Before Click******************");
		System.out.println("Displayed:"+checkbox.isDisplayed());
		System.out.println("Displayed:"+checkbox.isEnabled());
		System.out.println("Displayed:"+checkbox.isSelected());
		
		for(WebElement ac:Checkbox) {
			if(!ac.isSelected()) {
				ac.click();
			}
		}
		System.out.println("*************After Click******************");
		System.out.println("Displayed:"+checkbox.isDisplayed());
		System.out.println("Displayed:"+checkbox.isEnabled());
		System.out.println("Displayed:"+checkbox.isSelected());

	}
	
}
