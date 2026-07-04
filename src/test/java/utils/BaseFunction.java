package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseFunction {
  
  protected WebDriver driver;
  @BeforeTest(alwaysRun=true)
	public void lunchBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blazedemo.com/");
		
	}
	@AfterTest(alwaysRun=true)
	public void quiteBrowser() {
		System.out.println("========= After =================");
	driver.quit();
	}
}
