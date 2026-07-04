package Class_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Class_Practice.BaseFunctions;

public class A_15_Cricket_WebTable extends BaseFunctions{
	
	public static void main(String[] args) {
		lunchBrowser("Chrome");
		lunchURL("https://www.cricbuzz.com/live-cricket-scorecard/91778/aus-vs-ind-1st-test-india-tour-of-australia-2024-25");
	
		List<WebElement> headers = driver.findElements(By.xpath("(//div[@id='scard-team-2-innings-1'])[2]/div[1]/div/div/div[1]"));
		System.out.println("Total No.Of Headers"+headers.size());
		
		for(WebElement ah:headers) {
			System.out.println(ah.getText());
		}
	
	}

}
