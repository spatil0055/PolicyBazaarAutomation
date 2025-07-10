package testRunner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
//		".//Features/TC_02_CalculatorWorkflow.feature",".//Features/TC_04_ContactUsPage.feature",".//Features/TC_05_HealthInsurance.feature",
//		".//Features/TC_06_PolicyBazaarPartners.feature",".//Features/TC_03_CarInsurance.feature"
			features = {".//Features/TC_02_CalculatorWorkflow.feature",".//Features/TC_04_ContactUsPage.feature",".//Features/TC_05_HealthInsurance.feature",
					".//Features/TC_06_PolicyBazaarPartners.feature",".//Features/TC_03_CarInsurance.feature"},
			glue = {"stepDefinitions", "hooks"},
			plugin = {"pretty","io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}
//			dryRun = false,
//			monochrome = true,
//			publish = true
		)
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

}
