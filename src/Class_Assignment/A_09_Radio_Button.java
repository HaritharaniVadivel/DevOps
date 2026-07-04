package Class_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Class_Practice.BaseFunctions;

public class A_09_Radio_Button extends BaseFunctions {

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://echoecho.com/htmlforms10.htm");
		
		
	List<WebElement> radiobutton =	driver.findElements(By.xpath("//td[@class='table5']/input"));
	System.out.println("Total No.Of ChechBoxs:"+radiobutton.size());
	
	WebElement button = driver.findElement(By.xpath("//td[@class='table5']/input"));
	
	System.out.println("***************Before Click********************");
	System.out.println("IS Displayed:"+button.isDisplayed());
	System.out.println("IS Displayed:"+button.isEnabled());
	System.out.println("IS Displayed:"+button.isSelected());
	
	
//	for(int i=0; i<radiobutton.size(); i++) {
//		radiobutton.get(i).click();
//	}
	
	for(WebElement arb: radiobutton) {
		if(!arb.isSelected()) {
		arb.click();
	}
	}
	sleep();
	System.out.println("******************After Click*****************");
	System.out.println("Dispalyes:"+button.isDisplayed());
	System.out.println("Enabled:"+button.isEnabled());
	System.out.println("Clicked:"+button.isSelected());	
	
	for(WebElement allrb:radiobutton) {
		allrb.click();
	}
	sleep();
	System.out.println("******************Again Click*****************");
	System.out.println("Dispalyes:"+button.isDisplayed());
	System.out.println("Enabled:"+button.isEnabled());
	System.out.println("Clicked:"+button.isSelected());	
	

	
}
}
