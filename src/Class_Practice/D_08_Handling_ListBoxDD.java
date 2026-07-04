package Class_Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class D_08_Handling_ListBoxDD extends BaseFunctions {

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://omayo.blogspot.com/");
		
		Select sc = new Select(driver.findElement(By.id("multiselect1")));
		System.out.println("Total Value Of Size:"+sc.getOptions().size());
//	
//		//WebElement select = driver.findElement(By.xpath("//select[@id='multiselect1']/option[2]"));
//		//Select sc1= new Select(select);
//		sc.selectByVisibleText("Swift");
//		sc.selectByVisibleText("Audi");
//		sc.selectByVisibleText("Hyundai");
		
		List<WebElement> options = sc.getOptions();
		for(WebElement alloptions:options ) {
			System.out.println("Name Of The Value:"+alloptions.getText());
		}
		sc.selectByVisibleText("Audi");
		sleep();
		sc.selectByIndex(1);
		sc.selectByVisibleText("Hyundai");
		sleep();
		sc.deselectByIndex(2);
		sc.deselectByVisibleText("Audi");
		sleep();
	driver.close();
	}
}
