package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.Test;

public class D_14_2_ParallelExecution {

	@Test
	public void test1() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.co.in");
	}

	@Test
	public void test2() {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.facebook.com");
	}
	
	@Test
	public void test3() {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.youtube.com");
	}
	
	@Test
	public void test4() {
		WebDriver driver = new SafariDriver();
		driver.get("https://www.flipkart.com");
	}
}
