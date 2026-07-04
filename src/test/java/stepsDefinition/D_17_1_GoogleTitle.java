package stepsDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class D_17_1_GoogleTitle {

	
	@Given("The user launch google URL")
	public void the_user_launch_google_url() {
	     System.out.println("URL is calling");
	}

	@When("The user reads page title")
	public void the_user_reads_page_title() {
	 System.out.println("Reading page title");   
	}

	@Then("The use validate page title")
	public void the_use_validate_page_title() {
	    System.out.println("Page title validates");
	
	}

}
