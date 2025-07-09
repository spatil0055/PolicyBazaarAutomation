package testRunner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
			//".//Features/CalculatorWorkflow.feature",".//Features/ContactUsPage.feature",".//Features/HealthInsurance.feature"
		//".//Features/PolicyBazaarPartners.feature",
			features = {".//Features/CarInsurance.feature",".//Features/CalculatorWorkflow.feature",".//Features/ContactUsPage.feature",".//Features/HealthInsurance.feature",
					".//Features/PolicyBazaarPartners.feature"},
			glue = {"stepDefinitions", "hooks"},
			plugin = {"pretty","io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}
//			dryRun = false,
//			monochrome = true,
//			publish = true
		)
public class TestRunner extends AbstractTestNGCucumberTests {

}
