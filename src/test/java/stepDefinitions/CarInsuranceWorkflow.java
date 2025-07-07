package stepDefinitions;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CarInsurancePage;
import pageObjects.HomePage;

public class CarInsuranceWorkflow {
	
	HomePage homePageObject;
	CarInsurancePage carInsuranceObject;
	
	@Given("User navigate to the PolicyBazaar car insurance page")
	public void user_navigate_to_the_policy_bazaar_car_insurance_page() {
		homePageObject = new HomePage(BaseClass.getDriver());
		System.out.println("-----------------------------");
		System.out.println("Home page is opened.");
	    homePageObject.clickCarInsurance();
		
	}

	@When("User proceed without entering a car number")
	public void user_proceed_without_entering_a_car_number() {
		carInsuranceObject = new CarInsurancePage(BaseClass.getDriver());
		carInsuranceObject.navigateToCarInsurance();
		carInsuranceObject.continueWithouCarNumber();
	}

	@When("User fill in the required car details")
	public void user_fill_in_the_required_car_details() {
		carInsuranceObject.setCity("Delhi");
		carInsuranceObject.setCarBrand("Maruti 800");
		carInsuranceObject.setFuelType("LPG");
		
	}

	@When("User enter an invalid email or phone number")
	public void user_enter_an_invalid_email_and_phone_number() {
	    carInsuranceObject.setName("Bruce Wayne");
	    carInsuranceObject.setMobileNumber("7777777");
	}

	@Then("User should see an error message for invalid contact details")
	public void user_should_see_an_error_message_for_invalid_contact_details() {
	    boolean status = carInsuranceObject.validateErrorMessage();

	}

	@Then("retrive and print the error message")
	public void retrive_and_print_the_error_message() {
	    String errMessage = carInsuranceObject.getErrorMsg();
	}



	

}
