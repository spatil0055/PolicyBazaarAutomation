package hooks;

import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.*;

public class Hooks {
	WebDriver driver;
	Properties properties;

	@Before
	public void setup() throws Exception {

		driver = BaseClass.initilizeBrowser();
		properties = BaseClass.getProperties();

		String baseUrl = properties.getProperty("appURL");

		driver.get(baseUrl);

	}

	@After
	public void tearDown() {

		driver.quit();

	}

//	@AfterStep
//	public void addScreenshot(Scenario scenario) {
//
//		// this is for cucumber junit report
//		if (scenario.isFailed()) {
//
//			TakesScreenshot ts = (TakesScreenshot) driver;
//			byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//			scenario.attach(screenshot, "image/png", scenario.getName());
//
//		}
//
//	}

}
