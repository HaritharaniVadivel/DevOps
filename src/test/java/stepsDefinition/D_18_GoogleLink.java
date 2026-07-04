package stepsDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class D_18_GoogleLink {

	WebDriver driver;
	
	@Before
	public void lunchBrowser() {
		driver = new ChromeDriver();
	}
	@Given("User lunch google page {string}")
	public void user_lunch_google_page(String string) {
	   driver.manage().window().maximize();
	   driver.get(string);
	}

	@When("user click on gmail")
	public void user_click_on_gmail() {
	   WebElement gmaillink = driver.findElement(By.linkText("Gmail"));
	   gmaillink.click();
	}

	@Then("user validate gmail page")
	public void user_validate_gmail_page() {
	  System.out.println("Title_1"+driver.getTitle());
	}

	@When("user close the browser")
	public void user_close_the_browser() {
	 driver.quit();
	}
	
	
	@When("User click image link")
	public void user_click_image_link() {
	   WebElement imagelink =driver.findElement(By.linkText("Images")); 
	   imagelink.click();
	}

	@Then("User validate image page")
	public void user_validate_image_page() {
	    System.out.println("Title_2:"+driver.getTitle());
	}

	@When("User click Advartising link")
	public void user_click_advartising_link() {
	 driver.findElement(By.linkText("Advertising")).click();
	}

	@Then("User validate Advartising page")
	public void user_validate_advartising_page() {
	 System.out.println("Title_3:"+driver.getTitle());
	}

	
	}

	

