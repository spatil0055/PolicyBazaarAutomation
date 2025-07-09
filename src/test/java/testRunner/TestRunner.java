package testRunner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
<<<<<<< HEAD
			features = {".//Features/PolicyBazaarPartners.feature",".//Features/ContactUsPage.feature"},
			glue = {"stepDefinitions", "hooks"}
=======
			features = {
					".//Features/HealthInsurance.feature"},
			glue = {"stepDefinitions", "hooks"},
			plugin = {"pretty","io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}
>>>>>>> f00bec9d086d179fcbe1cae0e0eed6f3e8d70f15
//			dryRun = false,
//			monochrome = true,
//			publish = true
		)
public class TestRunner extends AbstractTestNGCucumberTests {

}
