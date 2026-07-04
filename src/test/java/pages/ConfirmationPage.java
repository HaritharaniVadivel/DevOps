package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ConfirmationPage {

    WebDriver driver;

 
    By purchaseBtn = By.cssSelector("input[value='Purchase Flight']");

   
    By text = By.xpath("//div[@class='container hero-unit']/h1");
    public ConfirmationPage(WebDriver driver) {
        this.driver = driver;
    }
    
    public String gettitle() {
    	
    	driver.findElement(purchaseBtn).click();
    	
    	String title = driver.getTitle();
    	System.out.println("Get The Current Page Title: "+title);
    	Assert.assertTrue(title.contains("Confirmation"),"Test Fail: Title Not Matched!........");
    	System.out.println("Page Title Is Matched!......");
    	return driver.getTitle();
    	
    	
    }
    
    public void conformmessage() {
    	 //driver.findElement(purchaseBtn).click();
    	String message = driver.findElement(text).getText();
    	 System.out.println("Conformation Message Is: "+message);
    }
    
}