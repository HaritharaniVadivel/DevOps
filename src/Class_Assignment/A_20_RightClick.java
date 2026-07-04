package Class_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Class_Practice.BaseFunctions;

public class A_20_RightClick extends BaseFunctions{

	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		Actions ac = new Actions(driver);
		lunchURL("https://demo.guru99.com/test/simple_context_menu.html");
		
		//Find Right Click button
		WebElement rightclick = driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		//Print the button text in console
		System.out.println("Button Name:"+rightclick.getText());
		//To helps the right click
	
		ac.contextClick(rightclick).build().perform();
		//After right click To find the location on text
		List<WebElement> list = driver.findElements(By.xpath("//ul[@class='context-menu-list context-menu-root']/li"));
		//List of menu using loop method
		for(int i=0; i<list.size(); i++) {
			//To print the menu name in console 
			System.out.println("Menu Name:"+list.get(i).getText());
			//automatically move to all menus
			//ac.moveToElement(rightclick).build().perform();
		}
		//sleep();
	//driver.close();
	}
}
