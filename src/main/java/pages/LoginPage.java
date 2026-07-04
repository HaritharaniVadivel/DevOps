package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class LoginPage {

    WebDriver driver;
   
    public LoginPage(WebDriver driver) {
        //super(driver);
        this.driver = driver;
    }

     By signin = By.id("signin");
     By username = By.id("username");
    By usernamelist = By.id("react-select-4-option-0-0");
     By password = By.id("password");
    By passwordlist = By.id("react-select-3-option-0-0");
     By loginButton = By.id("login-btn");
    By loginMessage = By.className("api-error");

    public void login() throws InterruptedException {

    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	 
        driver.findElement(signin).click();
        Thread.sleep(2000);

        driver.findElement(username).click();
        WebElement userOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(text(),'demouser')]")
                )
            );
        userOption.click();
        
        driver.findElement(password).click();
        driver.findElement(passwordlist).click();
        
        driver.findElement(loginButton).click();

    }
    
    public void LoginWithInvalidecredentials() throws InterruptedException {
    	 driver.findElement(signin).click();
         Thread.sleep(2000);
    	driver.findElement(username).sendKeys("haritha");
    	driver.findElement(username).sendKeys(Keys.ENTER);
    	driver.findElement(password).click();
    	Thread.sleep(2000);
    	driver.findElement(password).sendKeys("haru4w6");
    	driver.findElement(password).sendKeys(Keys.ENTER);
    	driver.findElement(loginButton).click();
    	String EM= driver.findElement(loginMessage).getText();
    	System.out.println("Error Message Is : "+EM);
    }
    
    public void LoginWithEmptyField() throws InterruptedException {
    	 driver.findElement(signin).click();
         Thread.sleep(2000);

    	 driver.findElement(loginButton).click();
    	String ErrorMessage =  driver.findElement(loginMessage).getText();
    	System.out.println("Error Message Is :"+ErrorMessage);
    }
}