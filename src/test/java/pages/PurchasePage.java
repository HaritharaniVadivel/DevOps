package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PurchasePage {

    WebDriver driver;
    WebDriverWait wait;

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By firstname = By.id("inputName");
    By address = By.id("address");
    By city = By.id("city");
    By state = By.id("state");
    By zipcode = By.id("zipCode");

    By cardType = By.name("cardType");
    By cardNumber = By.id("creditCardNumber");
    By cardMonth = By.id("creditCardMonth");
    By cardYear = By.id("creditCardYear");
    By nameOnCard = By.id("nameOnCard");

    By purchaseBtn = By.cssSelector("input[value='Purchase Flight']");
    
    By text = By.xpath("//div[@class='container hero-unit']/h1");

    public void fillPassengerDetails(String fn, String add, String cy,
                                     String st, String zc, String card,
                                     String cnum, String cm, String cyear, String cname) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstname));

        driver.findElement(firstname).sendKeys(fn);
       // driver.findElement(firstname).clear();
        
        driver.findElement(address).sendKeys(add);
       // driver.findElement(address).clear();
        
        driver.findElement(city).sendKeys(cy);
        //driver.findElement(city).clear();
        
        driver.findElement(state).sendKeys(st);
       // driver.findElement(state).clear();
        
        driver.findElement(zipcode).sendKeys(zc);
       // driver.findElement(zipcode).clear();
        
        Select dropdown = new Select(driver.findElement(cardType));
        dropdown.selectByVisibleText(card);
       // driver.findElement(cardType).clear();
        
        driver.findElement(cardNumber).sendKeys(cnum);
       // driver.findElement(cardNumber).clear();
        
        driver.findElement(cardMonth).sendKeys(cm);
       // driver.findElement(cardMonth).clear();
        
        driver.findElement(cardYear).sendKeys(cyear);
       // driver.findElement(cardYear).clear();
        
        driver.findElement(nameOnCard).sendKeys(cname);
       // driver.findElement(nameOnCard).clear();
        //driver.findElement(purchaseBtn).click();
    }

  public void clickPurchase1() {
        driver.findElement(purchaseBtn).click();
        String message = driver.findElement(text).getText();
   	 System.out.println("Conformation Message Is: "+message);
    }
}