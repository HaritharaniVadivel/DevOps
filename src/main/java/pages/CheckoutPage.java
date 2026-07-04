package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

	WebDriver driver;
	
	By CheckOutButton = By.xpath("//div[@id=\"__next\"]/div/div/div[2]/div[2]/div[3]/div[3]");
	By FirstName = By.cssSelector("input[id='firstNameInput']");
	By LastName = By.cssSelector("input[id='lastNameInput']");
	By Address = By.cssSelector("input[id='addressLine1Input']");
	By State = By.cssSelector("input[id='provinceInput']");
	By PinCode = By.cssSelector("input[id='postCodeInput']");
	By Submit = By.cssSelector("button[id='checkout-shipping-continue']");
	By Message = By.id("confirmation-message");
	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
	}
	public void chechout(String fn, String ln, String add, String st, String pc) {
		driver.findElement(CheckOutButton).click();
		driver.findElement(FirstName).sendKeys(fn);
		driver.findElement(LastName).sendKeys(ln);
		driver.findElement(Address).sendKeys(add);
		driver.findElement(State).sendKeys(st);
		driver.findElement(PinCode).sendKeys(pc);
		driver.findElement(Submit).click();
	
	}
	public void GetMessage() {
		String text = driver.findElement(Message).getText();
		System.out.println("The Confirmation Message Is: "+text);
	}
	
}
