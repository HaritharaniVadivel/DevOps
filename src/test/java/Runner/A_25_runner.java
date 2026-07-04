package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features= {"src/test/resources/features/A_25_BeforeAfterCucumber.feature"},
					glue = {"stepsDefinition"})

public class A_25_runner {

}
