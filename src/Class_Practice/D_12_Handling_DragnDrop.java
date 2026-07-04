package Class_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class D_12_Handling_DragnDrop extends BaseFunctions {

	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		Actions ac = new Actions(driver);
		lunchURL("https://jqueryui.com/droppable/");
		
		WebElement frame = driver.findElement(By.className("demo-frame"));
	//Locate The Frame
		driver.switchTo().frame(frame);
		
		WebElement drag = driver.findElement(By.id("draggable"));
		WebElement drop = driver.findElement(By.id("droppable"));
	//draganddrop operation
		ac.dragAndDrop(drag, drop).build().perform();
	
	}
}
