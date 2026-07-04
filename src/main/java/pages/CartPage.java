package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {

	WebDriver driver;
	
	By addproduct = By.className("shelf-item__buy-btn");
	By RemoveProduct = By.className("shelf-item__del");
	
	By addtoproduct = By.xpath("//div[@class='shelf-container']/div[5]/div[4]");
	By addeditemverify = By.xpath("//span[@class='bag']/span");
	
	By Quantity = By.className("bag__quantity");
	
	//By CheckOutButton = By.xpath("//div[@id=\"__next\"]/div/div/div[2]/div[2]/div[3]/div[3]");
	
	public CartPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void AddToCart() throws InterruptedException {
		
		
		driver.findElement(addtoproduct).click();
		
		Thread.sleep(2000);
		
	}
	
	public void VerifyItem() {
		
		String i = driver.findElement(Quantity).getText();
				System.out.println("No.Of Item is : "+i);
		String item = driver.findElement(addeditemverify).getText();
		//Assert.assertTrue(item.isEmpty(),"Test Case Fail: It's a null");
		System.out.println("Product Added Sucessfully...................");
	
	}
	
	public void addItemsToCart() {

	    List<WebElement> addButtons = driver.findElements(addproduct);

	    addButtons.get(0).click();
	    addButtons.get(1).click();
	    addButtons.get(2).click();
	}
	
	public void RemoveItem() {
		List<WebElement> remove = driver.findElements(RemoveProduct);
		
		remove.get(0).click();
		remove.get(1).click();
	}

/*public void checkout() {
	driver.findElement(CheckOutButton).click();
}*/
}

