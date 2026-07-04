package Class_Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class D15_HandlingJavaScriptExecutorInterface extends BaseFunctions{

	public static void main(String[] args) {
	
		
	lunchBrowser("Chrome");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	lunchURL("https://demoqa.com");
	
	
	
	
	WebElement el = driver.findElement(By.xpath("(//div[@class='card-body']/h5)[3]"));
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("argument[0].click();",el );
	
	}
}