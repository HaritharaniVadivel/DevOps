package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features= {"src/test/resources/features/GoogleLink.feature"},
					glue = {"stepsDefinition"}, tags="@Alltest")

public class GoogleLink_Runner {

	/* Single Scenario = "@Gmail"
	 * 
	 * 
	 * Multiple Scenario = "@Gmail or @Image"
	 * 
	 * 
	 * Skip Scenario = "not @Gmail"
	 * 
	 * 
	 * All Scenarios = "@Alltest"-->Define in feature file
	 */
}
