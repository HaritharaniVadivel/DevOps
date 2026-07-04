package LMS_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class A_2_LoginPage_POM  {
	
	WebDriver driver;
	
	@FindBy(id="username")
	WebElement username ;
	@FindBy(id="password")
	WebElement password;
	@FindBy(id="submit")
	WebElement loginbutton;
	
	
	public void setup() {
	 PageFactory.initElements(driver, this);

	}
	
	@BeforeMethod
	public void lunchBrowser() {
		driver = new ChromeDriver();
		setup();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	
	@Test
	public void logInPage() throws InterruptedException {
		username.sendKeys("student");
		password.sendKeys("password123");
		driver.findElement(By.id("submit")).click();
		Thread.sleep(4000);
	}
	
	@AfterMethod
	public void closeBrowser() {
		driver.quit();
	}
		
		
	}


