package stepDefinitions;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import pageObjects.HomePage;

public class BaseStep {
	
	public static HomePage homePageObject = new HomePage(BaseClass.getDriver());
	
	

}
