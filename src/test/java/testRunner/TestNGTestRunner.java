package testRunner;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import utilities.AllureReportOpener;
import utilities.SSLBypass;

//@RunWith(Cucumber.class)
@CucumberOptions(
//		".//src//test//resources//Features/TC_01_Awards.feature",".//src//test//resources//Features/TC_02_CalculatorWorkflow.feature",".//src//test//resources//Features/TC_04_ContactUsPage.feature",
//		".//src//test//resources//Features/TC_05_HealthInsurance.feature",".//src//test//resources//Features/TC_06_PolicyBazaarPartners.feature"
		features = {".//src//test//resources//Features/TC_01_Awards.feature" },

		glue = { "stepDefinitions", "hooks"}, 
		plugin = { "pretty", "html:target/cucumber-reports/cucumber-report.html",
				"json:target/cucumber-reports/cucumber-report.json",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
				}, 
		dryRun = false, 
		monochrome = true
		
		)
public class TestNGTestRunner extends AbstractTestNGCucumberTests {
	@BeforeClass
	public void setup1() {
		SSLBypass.disableSSLValidation();
	}
	
	@AfterSuite
	public void afterSuite()
	{
		AllureReportOpener.openAllureReport();
	}
}
