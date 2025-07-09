package stepDefinitions;

import java.io.IOException;
import java.util.List;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import utilities.ExcelUtil;
import utilities.ScreenShot;

public class HealthInsuranceWorkflow {
	
	HomePage homePageObject;
	
	@Given("user navigate to the PolicyBazaar homepage")
	public void user_navigate_to_the_policy_bazaar_homepage() {
		BaseClass.getLogger().info("Got to Health Insurance menu --> retrive the insurance options");
	    homePageObject = new HomePage(BaseClass.getDriver());
	    System.out.println("-----------------------------");	    
	    System.out.println("Policy Bazar home page opened");
	}

	@When("user hover over the Health Insurance menu")
	public void user_hover_over_the_health_insurance_menu() throws IOException {
	    //hover to health insurance options
		homePageObject.hoverHealInsuranceMenu();
		ScreenShot.screenShotTC(BaseClass.getDriver(), "HealtInsuranceOptions");
	}

	@Then("user retrieve all menu items under Health Insurance and print count")
	public void user_retrieve_all_menu_items_under_health_insurance_and_print_count() {
	    //get total number of health Insurance
		BaseClass.getLogger().info("Count the list options --> Display list");
		int totalOptions = homePageObject.getCountOfHealthInsuranceOptions();
		ExcelUtil.writeDataIntoExcel("HealthInsurance", 1, 0, String.valueOf(totalOptions));
	}

	@Then("user display the list of menu items")
	public void user_display_the_list_of_menu_items() {
	    //get list of health Insurance options
		List<String> healthInsuranceOptions = homePageObject.getHealthInsuranceOptionsList();
		int r=1;
		for(String option: healthInsuranceOptions) {
			ExcelUtil.writeDataIntoExcel("HealthInsurance", r++, 1, option);
		}
	}

}
