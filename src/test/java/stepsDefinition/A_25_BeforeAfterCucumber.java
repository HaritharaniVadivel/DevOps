package stepsDefinition;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class A_25_BeforeAfterCucumber {
	
	WebDriver driver;
	Alert alt;
	@Before
	public void lunchBrowser() {
		driver = new ChromeDriver();
	}
	@Given("User lunch the URL ")
	public void user_lunch_the_url() {
	    driver.manage().window().maximize();
	    driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	}

	@When("User double click the button")
	public void user_double_click_the_button() {
		Actions ac = new Actions(driver);
	    WebElement doubleclick = driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
	    ac.doubleClick(doubleclick).build().perform();
	}

	@When("User get the text from alert")
	public void user_get_the_text_from_alert() throws InterruptedException {
	    
	    alt = driver.switchTo().alert();
	    Thread.sleep(4000);
	    System.out.println(alt.getText());
	    }

	@When("User accept the alert")
	public void user_accept_the_alert() {
	    alt.accept();
	}

	@Then("User close the browser")
	public void user_close_the_browser() {
	    driver.quit();
	}


}
