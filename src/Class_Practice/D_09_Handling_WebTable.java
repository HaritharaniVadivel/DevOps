package Class_Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class D_09_Handling_WebTable extends BaseFunctions {

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://money.rediff.com/gainers/bse/daily/groupa?src=gain_lose");
		
		//WebTable Header Title Fetching
		List<WebElement> headers = driver.findElements(By.xpath("//table[@class='dataTable']/thead/tr/th"));
		System.out.println("Total No.Of Headers:"+headers.size());
		
//		//Headers manually fetching
//		System.out.println("Name Of The Header:"+headers.get(0).getText());//1st header
//		System.out.println("Name Of The Header:"+headers.get(2).getText());//3rd
//		System.out.println("Name Of The Header:"+headers.get(3).getText());//4th
	System.out.println("Name Of All Headers:");
		for(WebElement ah:headers) {
			System.out.println(ah.getText());
		}
	
	/*List<WebElement> body = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td"));
	System.out.println("Total No.Og Body:"+body.size());
	
	for(WebElement ab:body) {
		System.out.println();
	}*/
		String body = driver.findElement(By.xpath("//table[@class='dataTable']/tbody/tr")).getText();
		System.out.println("Name Of Table :"+body);
	
	}
}
