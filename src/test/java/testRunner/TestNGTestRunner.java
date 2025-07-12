package testRunner;

import org.testng.annotations.AfterSuite;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import utilities.AllureReportOpener;

//@RunWith(Cucumber.class)
@CucumberOptions(
//		".//src//test//resources//Features/TC_02_CalculatorWorkflow.feature",".//src//test//resources//Features/TC_04_ContactUsPage.feature",".//src//test//resources//Features/TC_05_HealthInsurance.feature",
//		".//src//test//resources//Features/TC_06_PolicyBazaarPartners.feature",".//src//test//resources//Features/TC_03_CarInsurance.feature",".//src//test//resources//Features/TC_08_TermInsurance.feature",".//src//test//resources//Features/TC_07_SignIn.feature
		features = { ".//src//test//resources//Features/TC_06_PolicyBazaarPartners.feature" },

		glue = { "stepDefinitions", "hooks" }, 
		plugin = { "pretty", "html:target/cucumber-reports/cucumber-reports.html",
				"json:target/cucumber-reports/cucumber.json",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
				}, 
		dryRun = false, 
		monochrome = true, 
		publish = true
		)
public class TestNGTestRunner extends AbstractTestNGCucumberTests {
	@AfterSuite
	public void afterSuite()
	{
		AllureReportOpener.openAllureReport();
	}
}
