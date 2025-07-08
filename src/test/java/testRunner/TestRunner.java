package testRunner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
			features = {".//Features/CalculatorWorkflow.feature",".//Features/CarInsurance.feature",
					".//Features/HealthInsurance.feature"},
			glue = {"stepDefinitions", "hooks"}
//			dryRun = false,
//			monochrome = true,
//			publish = true
		)
public class TestRunner extends AbstractTestNGCucumberTests {

}
