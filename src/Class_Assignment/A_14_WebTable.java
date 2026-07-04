package Class_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Class_Practice.BaseFunctions;

public class A_14_WebTable extends BaseFunctions{
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://autotestacademy.com/#/practice/tables");
		
		//Headers
		List<WebElement> headers = driver.findElements(By.xpath("//table[@id='employee-table']/thead/tr/th"));
		//System.out.println("Total Headers:"+headers.size());
		
		for(WebElement ah:headers) {
			System.out.print("|"+ah.getText());
		}
		
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='employee-table']/tbody/tr"));
		for(int i=0; i<rows.size(); i++) {
			List<WebElement> arows = driver.findElements(By.xpath("//table[@id='employee-table']/tbody/tr["+i+"]/td"));
		
		for(WebElement ar:arows) {
			System.out.print("| "+ar.getText());
		}
		System.out.println("");
		}
		
		
	}

}
