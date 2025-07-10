package stepDefinitions;

import java.util.List;

import org.openqa.selenium.WebElement;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.BasePage;
import pageObjects.ContactPage;
import pageObjects.HomePage;
import utilities.ExcelUtil;

public class ContactPageWorkflow {

    
    ContactPage contactPageObject;
    HomePage homePageObject = new HomePage(BaseClass.getDriver());

    @When("user scrolls down to the bottom of the page")
    public void user_scrolls_down_to_the_bottom_of_the_page() {
        homePageObject.scrollToBottom(); // Scroll using BasePage method
   
    }
    @When("user clicks on the Contact Us link using Actions")
    public void user_clicks_on_the_contact_us_link_using_actions() {
    	homePageObject.navigateToContactPage(); 
        
    }

    @Then("user should be redirected to the Contact Us page")
    public void user_should_be_redirected_to_the_contact_us_page() {
    	contactPageObject = new ContactPage(BaseClass.getDriver());
    	System.out.println("User is on Contact Us page.");
    }

    @Then("the page title should contain {string}")
    public void the_page_title_should_contain_contact_details(String string) {
    	String actualTitle = contactPageObject.getContactPageTitle();
    	ExcelUtil.writeDataIntoExcel("OfficeLocations",0 , 1, actualTitle);
    	String status = contactPageObject.validateContactPageTitle(string);
    	ExcelUtil.writeDataIntoExcel("OfficeLocations",1 , 1, status);
    	System.out.println("Validation of contach page title: "+status);
    	  
    }
    

    @Then("user stores the state names in a list")
    public void user_stores_the_state_names_in_a_list() {
    	List<String> statesList = contactPageObject.getStateNames();
    	int r=5;
    	for(String ele:statesList) {
    	ExcelUtil.writeDataIntoExcel("OfficeLocations",r, 1, ele);
    	r++;
    	}
    	System.out.println("State names stored in list.");
    }

    @Then("user displays the list and the total count of states")
    public void user_displays_the_list_and_the_total_count_of_states() {
       int totalStates = contactPageObject.displayStatesAndReturnCount();
       System.out.println("Total number of states where policyBazar offices located: "+ totalStates);
       ExcelUtil.writeDataIntoExcel("OfficeLocations", 5, 0, String.valueOf(totalStates));
    }
}
