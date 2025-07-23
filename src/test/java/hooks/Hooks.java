package hooks;

import java.io.ByteArrayInputStream;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import factory.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import utilities.PropertiesReader;

public class Hooks {
	WebDriver driver;
	Properties properties;

	@Before
	public void setup(Scenario scenario) throws Exception {
		String browser = Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getParameter("browser");

		driver = BaseClass.initilizeBrowser(browser);
		properties = PropertiesReader.getProperties();

		String baseUrl = properties.getProperty("appURL");

		driver.get(baseUrl);
	

	}

	@After
	public void tearDown(Scenario scenario) {
		if (scenario.isFailed()) {
			byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			Allure.addAttachment("Screenshot on Failure", new ByteArrayInputStream(screenshot));
		}
		if (driver != null)
			driver.quit();

	}



}
