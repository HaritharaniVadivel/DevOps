package Class_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Class_Practice.BaseFunctions;

public class A_13_WebTable extends BaseFunctions{

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://money.rediff.com/gainers/bse/daily/groupa?src=gain_lose");
		
		//Handling Headers
		List<WebElement> headers = driver.findElements(By.xpath("//table[@class='dataTable']/thead/tr/th"));
		sleep();
		//System.out.println("Total No.Of Headers:"+headers.size());
		for(WebElement ah:headers) {
			System.out.print("| "+ah.getText());
		}
		List<WebElement> tables = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td"));
		
		for(int i=0; i<tables.size(); i++) {
			List<WebElement> tables1 = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr["+i+"]/td"));
		for(WebElement atb:tables1) {
				System.out.print("|"+atb.getText());
		}
			System.out.println("");
		}
	}
}
