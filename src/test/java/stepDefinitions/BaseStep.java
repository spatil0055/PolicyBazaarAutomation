package stepDefinitions;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import pageObjects.HomePage;

public class BaseStep {
	
	public static HomePage homePageObject;
	
	@Given("user navigate to the Policybazaar homepage")
	public void navigate_to_Home_Page() {
		homePageObject = new HomePage(BaseClass.getDriver());
		System.out.println("Oened a home page.");
	}
	
	

}
