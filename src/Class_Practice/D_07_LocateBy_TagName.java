package Class_Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class D_07_LocateBy_TagName extends BaseFunctions{
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		//lunchURL("http://google.co.in");
		lunchURL("http://facebook.com");
		
		List<WebElement> totallinks = driver.findElements(By.tagName("a"));
		System.out.println("Total No.Of Links:"+totallinks.size());
		
		
		for(int i=0 ; i<totallinks.size() ; i++) {
			System.out.println("Name of Links:"+totallinks.get(i).getText());
		}
		quite();
	}

}
