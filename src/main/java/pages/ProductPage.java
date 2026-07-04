package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductPage {

	WebDriver driver;
	
	By ProductFilter = By.xpath("//span[text()='Samsung']");
	By productdetails = By.cssSelector("p[class='shelf-item__title']");
	
	public ProductPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void filterclick() {
		driver.findElement(ProductFilter).click();
		}
	
	public void productlist() {
		List<WebElement> list = driver.findElements(productdetails);	
		System.out.println("To Get Product Detils: ");
		for(WebElement allLest : list) {
			System.out.println(allLest.getText());
		}
	}
}
