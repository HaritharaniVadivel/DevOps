package Interview_Revisions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class POM  {

	WebDriver driver;
	public void LoginPage() {
	    //this.driver = driver;
	    //POM.initElements(driver, this);
	    org.openqa.selenium.support.PageFactory.initElements(driver, this);
	
	}
	
	@FindBy(name="email")
	WebElement username;
	
	@FindBy(name="pass")
	WebElement password;
	
	@FindBy(xpath="//span[text()='Log in']")
	WebElement login;
	
	@BeforeMethod
	public void lunchBroser() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		LoginPage();
		driver.manage().window().maximize();	
	}
	
	@Test
	public void logintest() {
		username.sendKeys("Haritharani@gmail.com");
		password.sendKeys("Hari@123");
		login.click();
	}
	
	@AfterMethod
	public void clodeBrowser() {
		driver.quit();
	}
	



}
