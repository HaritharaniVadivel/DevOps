package Class_Assignment;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Class_Practice.BaseFunctions;

public class A_21_DoubleClick extends BaseFunctions{

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		Actions ac = new Actions(driver);
		lunchURL("https://demo.guru99.com/test/simple_context_menu.html");
		
		//Handing Alert
		Alert alt;
		
		//Find Double click Button
		WebElement dclick = driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		ac.doubleClick(dclick).build().perform();
		alt = driver.switchTo().alert();
		sleep();
		//To print alert text in console
		System.out.println("Alert Text :"+alt.getText());
		//To accept alert(Click OK Button)
		alt.accept();
	
	
		driver.close();
	}
}
