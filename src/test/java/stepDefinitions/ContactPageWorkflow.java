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

public class ContactPageWorkflow {

    HomePage homePageObject;
    ContactPage contactPageObject;
   

    @Given("user navigates to the Policybazaar homepage")
    public void user_navigates_to_the_policybazaar_homepage() {
        homePageObject = new HomePage(BaseClass.getDriver());
        System.out.println("Navigated to Policybazaar homepage.");
    }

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

    @Then("the page title should contain {title}")
    public void the_page_title_should_contain_contact_details(String title) {
    	String actualTitle = contactPageObject.getContactPageTitle();
    	String status = contactPageObject.validateContactPageTitle(title);
    	System.out.println("Validation of contach page title: "+status);
    }
    

    @Then("user stores the state names in a list")
    public void user_stores_the_state_names_in_a_list() {
    	List<String> statesList = contactPageObject.getStateNames();
        System.out.println("State names stored in list.");
    }

    @Then("user displays the list and the total count of states")
    public void user_displays_the_list_and_the_total_count_of_states() {
       int totalStates = contactPageObject.displayStatesAndReturnCount();
       System.out.println("Total number of states where policyBazar offices located: "+ totalStates);
    }
}
