package utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class WebDriverFactory {
			WebDriver driver;
	public WebDriverFactory(WebDriver driver) {
			this.driver = driver;
		}
		public void click(By locators) {
			driver.findElement(locators).click();
		}
		public void type(By locators, String text) {
			driver.findElement(locators).sendKeys(text);
		}
	}

