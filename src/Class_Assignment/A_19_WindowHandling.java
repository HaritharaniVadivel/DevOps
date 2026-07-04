package Class_Assignment;
//import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;

import Class_Practice.BaseFunctions;

public class A_19_WindowHandling extends BaseFunctions{

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://demoqa.com");
		
		driver.findElement(By.xpath("//div[@id=\"root\"]/div/div/div[2]/div/a[3]/div")).click();
		driver.findElement(By.xpath("//div[@id='root']/div/div/div/div[1]/div/div/div[3]/div/ul/li[1]/a")).click();
	//New Tab
		/*driver.findElement(By.id("tabButton")).click();
		Set<String> child = driver.getWindowHandles();
		Iterator<String> it =child.iterator();
		String mainwindow = it.next();
		String childwindow = it.next();
		driver.switchTo().window(mainwindow);
		driver.switchTo().window(childwindow);
		String message = driver.findElement(By.xpath("//html/body/h1")).getText();
		System.out.println("Get Message:"+message);*/
		
	//New Window
		/*driver.findElement(By.id("windowButton")).click();
		Set<String> child = driver.getWindowHandles();
		Iterator<String> it =child.iterator();
		String mainwindow = it.next();
		String childwindow = it.next();
		driver.switchTo().window(mainwindow);
		driver.switchTo().window(childwindow);
		String message = driver.findElement(By.xpath("//html/body/h1")).getText();
		System.out.println("Get Message:"+message);*/
		
	//New Window Message
		driver.findElement(By.id("messageWindowButton")).click();
		Set<String> child = driver.getWindowHandles();
		Iterator<String> it =child.iterator();
		String mainwindow = it.next();
		String childwindow = it.next();
		System.out.println(mainwindow);
		//driver.switchTo().window(mainwindow);
		driver.switchTo().window(childwindow);
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		//wait.until(ExpectedConditions.textToBe(By.xpath("/html/body"), "Knowledge increases by sharing but not by saving. Please share this website with your friends and in your organization.Knowledge increases by sharing but not by saving. Please share this website with your friends and in your organization.Knowledge increases by sharing but not by saving. Please share this website with your friends and in your organization."));
		String message = driver.findElement(By.xpath("/html/body/text()")).getText();
		System.out.println("Get Message:"+message);
		
		
		//sleep();
		//driver.quit();
	}
}
