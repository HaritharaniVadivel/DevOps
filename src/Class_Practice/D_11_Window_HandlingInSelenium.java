package Class_Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class D_11_Window_HandlingInSelenium extends BaseFunctions{


	//iterator is same as for loop in java
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://naukri.com");
		
		System.out.println("GetTitle On Main page:"+driver.getTitle());
	
		String main = driver.getWindowHandle();
		System.out.println("MainWindow:"+main);
		
	//Click On MNC Button
		WebElement mnc = driver.findElement(By.xpath("//*[@id='trending-naukri-wdgt']/div/div[1]/a[2]"));
	JavascriptExecutor executor = (JavascriptExecutor)driver;
	executor.executeScript("arguments[0].click();",mnc);
	
	//String main = driver.getWindowHandle();	//Main window Property(ID)
	Set<String> child =driver.getWindowHandles();	//Set<String>
	
	Iterator<String> it = child.iterator();
	String mainwindow = it.next();
	String childwindow = it.next();
	System.out.println("MainWindow Id::"+mainwindow+"| "+"ChildWindow Id::"+childwindow);
	
	driver.switchTo().window(childwindow);
	
	driver.findElement(By.xpath("//*[@id=\"login_Layer\"]")).click();
	String text = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/div[2]/div[2]/div/div[2]/div/div[1]/a")).getText();
	System.out.println("Get Text:"+text);
	
	driver.switchTo().window(mainwindow);
	System.out.println("Get Title:"+driver.getTitle());
	
	driver.quit();
	}
}
