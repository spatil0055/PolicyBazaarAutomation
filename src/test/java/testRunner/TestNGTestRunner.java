package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
//		".//Features/TC_02_CalculatorWorkflow.feature",".//Features/TC_04_ContactUsPage.feature",".//Features/TC_05_HealthInsurance.feature",
//		".//Features/TC_06_PolicyBazaarPartners.feature",".//Features/TC_03_CarInsurance.feature",".//Features/TC_08_TermInsurance.feature",".//Features/TC_07_SignIn.feature
		features = { ".//Features/TC_01_Awards.feature",".//Features/TC_02_CalculatorWorkflow.feature",".//Features/TC_03_CarInsurance.feature",
				".//Features/TC_04_ContactUsPage.feature",".//Features/TC_05_HealthInsurance.feature", ".//Features/TC_06_PolicyBazaarPartners.feature",
				".//Features/TC_07_SignIn.feature",".//Features/TC_08_TermInsurance.feature",".//Features/TC_09_TravelInsuranceClaim.feature",
				 },

		glue = { "stepDefinitions", "hooks" }, 
		plugin = { "pretty", "html:test-output/cucumber-reports.html",
				"json:test-output/cucumber.json",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" }, 
		monochrome = true
//			dryRun = false,
//			monochrome = true,
//			publish = true
)
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

}
