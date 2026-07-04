package Class_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class D15_ScrollScenarioInSelenium extends BaseFunctions {
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://omayo.blogspot.com/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,2000)");   //From Top to Bottom 0 to 2000
//		sleep();
//		js.executeScript("window.scrollBy(0,-500)");   //From Buttom To top 0 to -500
		
		//From Top To Bottom on the page
//		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
//		sleep();
		//Bottom to Top On page
//		js.executeScript("window.scrollTo(0,0)");
		
		//below, scroll till the element is visible on the page
		WebElement table = driver.findElement(By.id("table1"));
		//js.executeScript("arguments[0].scrollIntoView(true) , arguments[1].click()",table);
		
		//more then one functions
		js.executeScript("arguments[0].scrollIntoView(true)",table);
		
	}

}
