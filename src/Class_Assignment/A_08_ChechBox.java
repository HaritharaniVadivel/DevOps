
package Class_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Class_Practice.BaseFunctions;

public class A_08_ChechBox extends BaseFunctions {

		public static void main(String[] args) {
			
			lunchBrowser("Chrome");
			lunchURL("https://echoecho.com/htmlforms09.htm");
			
		List<WebElement> checkbox =	driver.findElements(By.xpath("(//td[@class='table5'])[2]/input"));
		System.out.println("Total No.Of ChechBoxs:"+checkbox.size());
		
		WebElement box = driver.findElement(By.xpath("//td[@class='table5']/input"));
		System.out.println("***************Before Click********************");
		System.out.println("IS Displayed:"+box.isDisplayed());
		System.out.println("IS Displayed:"+box.isEnabled());
		System.out.println("IS Displayed:"+box.isSelected());
		
		for(WebElement ac:checkbox) {
			if(!ac.isSelected()) {
			ac.click();
			
			}
					
		}
		System.out.println("******************After Click*****************");
		System.out.println("Dispalyes:"+box.isDisplayed());
		System.out.println("Enabled:"+box.isEnabled());
		System.out.println("Clicked:"+box.isSelected());	
		
		for(WebElement allc:checkbox) {
			allc.click();
		}
		System.out.println("******************Again Click*****************");
		System.out.println("Dispalyes:"+box.isDisplayed());
		System.out.println("Enabled:"+box.isEnabled());
		System.out.println("Clicked:"+box.isSelected());	

		
}
}