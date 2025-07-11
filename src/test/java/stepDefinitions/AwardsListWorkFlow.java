package stepDefinitions;

import java.io.IOException;
import java.util.List;

import factory.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AwardPage;
import utilities.ExcelUtil;
import utilities.ScreenShot;

public class AwardsListWorkFlow {
	
		AwardPage awardPageObject;
	
	@When("user scroll down to the bottom of the page and click on the Awards link")
	public void user_scroll_down_to_the_bottom_of_the_page_and_click_on_the_awards_link() {
	    // Write code here that turns the phrase above into concrete actions
	    BaseStep.homePageObject.clickAwardSection();
	    BaseClass.getLogger().info("Go to Award Section --> Retrieve Award List");
	}

	@Then("user should be redirected to the Awards page")
	public void user_should_be_redirected_to_the_awards_page() {
	    // Write code here that turns the phrase above into concrete actions
		awardPageObject=new AwardPage(BaseClass.getDriver());
	    String awardtitle=awardPageObject.awardPageTitle();
	    ExcelUtil.writeDataIntoExcel("Awards", 1, 0, awardtitle);
	}

	@Then("user retrieve all award entries listed for the year 2024 and display count")
	public void user_retrieve_all_award_entries_listed_for_the_year(){
	    // Write code here that turns the phrase above into concrete actions
	    awardPageObject.hoverToAwardListSection();
	    int awardCount=awardPageObject.getCountOfAwards();
	    
	    
	    ExcelUtil.writeDataIntoExcel("Awards", 1, 1, String.valueOf(awardCount));
	}

	@Then("user display the list of awards")
	public void user_display_the_list_of_awards_and_the_total_count() throws IOException {
	    // Write code here that turns the phrase above into concrete actions
		BaseClass.getLogger().info("Retrieved Award List");
	    List<String> awardList=awardPageObject.getAwardList();
	    
	    ScreenShot.screenShotTC(BaseClass.getDriver(), "AwarsList");
	    
	    int r=1;
	    for(String award:awardList) {
	    	ExcelUtil.writeDataIntoExcel("Awards", r++, 2, award);
	    }
	   
	}
	

}
