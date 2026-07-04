package Interview_Revisions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WithOutPageFactory {

	WebDriver driver;
	
	By emainid = By.name("email");
	By password = By.name("pass");
	By loginbutton = By.xpath("//span[text()='Log in']");
	
	@BeforeMethod
	public void LunchBrowser() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
	}
	
	@Test
	public void LoginPage() {
		driver.findElement(emainid).sendKeys("haritharani@gmail.com");
		driver.findElement(password).sendKeys("Hari");
		driver.findElement(loginbutton).click();
	}

	@AfterMethod
	public void ClodeBrowser() {
		driver.quit();
		
	}
}
