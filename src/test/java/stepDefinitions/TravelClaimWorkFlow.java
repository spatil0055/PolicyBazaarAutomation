package stepDefinitions;

import java.io.IOException;
import java.util.List;

import factory.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.TravelClaimInfo;
import utilities.ExcelUtil;
import utilities.ScreenShot;

public class TravelClaimWorkFlow {
	
		TravelClaimInfo travelClaimObject;
	
	@When("user hovers over the Claims menu")
	public void user_hovers_over_the_claims_menu() {
	    BaseStep.homePageObject.hoverClaimSection();
	    BaseClass.getLogger().info("Go to Travel Claim Section --> Retreive Process List and Document Checklist");
	}

	@When("user clicks on Know More About Filing Claim")
	public void user_clicks_on_know_more_about_filing_claim() {
	    BaseStep.homePageObject.clickClaimSection();
	}

	@When("user selects Travel Insurance from the product list")
	public void user_selects_travel_insurance_from_the_product_list() {
	    travelClaimObject=new TravelClaimInfo(BaseClass.getDriver());
	    travelClaimObject.clickTravelClaim();
	}

	@Then("user should see the cashless claim process steps and display process list")
	public void user_should_see_the_cashless_claim_process_steps() throws IOException {
	    List<String> processList=travelClaimObject.getProcessList();
	    
	    ScreenShot.screenShotTC(BaseClass.getDriver(), "ClaimProcessList");
	    
		int r=1;
	    for(String process:processList) {
	    	ExcelUtil.writeDataIntoExcel("TravelClaim", r++, 0, process);
	    }
	    BaseClass.getLogger().info("Retrieved Process List");
	}

	@Then("user should see the list of documents required for a travel insurance claim and display it")
	public void user_should_see_the_list_of_documents_required_for_a_travel_insurance_claim() throws IOException {
		List<String> docList=travelClaimObject.getDocChecklist();
		int r=1;
		ScreenShot.screenShotTC(BaseClass.getDriver(),"DocumentRequired");
	    for(String doc:docList) {
	    	ExcelUtil.writeDataIntoExcel("TravelClaim", r++, 1, doc);
	    }
	    BaseClass.getLogger().info("Retrieved Document Checklist");
	}

}
