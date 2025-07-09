package stepDefinitions;

import java.util.List;

import factory.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;


public class OurPartnersWorkflow {
	
	HomePage homePageObject;
	
	@When("user scroll to the Our Partners section")
	public void user_scroll_to_the_section() {
	   homePageObject=new HomePage(BaseClass.getDriver());
		homePageObject.navigateToOurPartners();
	}

	@Then("user should retrieve all partner elements displayed")
	public void user_should_retrieve_all_partner_elements_displayed() {
	    List <String> PartnersList=homePageObject.listOfPartners();
	    System.out.println("The List of Partners is stored in a list");
	}

	@Then("user display the total number of partners listed")
	public void user_display_the_total_number_of_partners_listed() {
		int totalPartners = homePageObject.displayListOfPartners();
	    
	}


}
