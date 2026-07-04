package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ReservePage {

	WebDriver driver;

	//final String selectFlight = "//td[text()='%s']";
	By selectfight = By.xpath("//input[@type='submit']");
	public ReservePage(WebDriver driver) {
		this.driver = driver;
	}

	
	public void selectFlight() {
		
		//driver.findElement(selectfight).click();
		List<WebElement> button = driver.findElements(selectfight);
		button.get(2).click();
	}
	
}
