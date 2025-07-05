package testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
			features = {".//Features/CalculatorWorkflow.feature"},
			glue = {"stepDefinitions", "hooks"}
//			dryRun = false,
//			monochrome = true,
//			publish = true
		)
public class TestRunner {

}
