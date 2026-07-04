package Class_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import Class_Practice.BaseFunctions;

public class A_07_Google extends BaseFunctions{

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://www.google.co.in");
		
		//To Find Seach Text Feild
		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("Automation Testing");
		
		sleep();
		List<WebElement> suggestion = driver.findElements(By.xpath("//div[@role='presentation']/ul/li/div/div[2]/div[1]/div[1]/span"));
		System.out.println("Total No.Of Suggestions:"+suggestion.size());
		
		for(int i=0 ; i<suggestion.size() ;i++) {
		System.out.println("Name Of Suggestions:"+suggestion.get(i).getText());	
		}
		
		//Hit Enter
		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys(Keys.ENTER);
		
		//sleep();
		//driver.close();
	}
}
