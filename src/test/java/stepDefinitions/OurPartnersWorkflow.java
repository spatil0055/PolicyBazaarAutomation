package stepDefinitions;

import java.io.IOException;
import java.util.List;

import factory.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import utilities.ScreenShot;

import utilities.ExcelUtil;

public class OurPartnersWorkflow {

//	HomePage homePageObject = new HomePage(BaseClass.getDriver());

	@When("user scroll to the Our Partners section")
	public void user_scroll_to_the_section() {
		BaseClass.getLogger().info("Go to Home Page --> Move to Partners Section");
		BaseStep.homePageObject.navigateToOurPartners();

	}

	@Then("user should retrieve all partner elements displayed")

	public void user_should_retrieve_all_partner_elements_displayed() throws IOException {
		BaseClass.getLogger().info("Display the list of partners");
		List<String> PartnersList = BaseStep.homePageObject.listOfPartners();
		int r = 1;
		String na = "Name not Available";
		for (String ele : PartnersList) {
			if (!ele.isEmpty())
				ExcelUtil.writeDataIntoExcel("Partners", r++, 1, ele);
			else
				ExcelUtil.writeDataIntoExcel("Partners", r++, 1, na);

		}
		System.out.println("The List of Partners is stored in a list");
		ScreenShot.screenShotTC(BaseClass.getDriver(), "Partners");
	}

	@Then("user display the total number of partners listed")
	public void user_display_the_total_number_of_partners_listed() {
		
		int totalPartners = BaseStep.homePageObject.displayListOfPartners();

		ExcelUtil.writeDataIntoExcel("Partners", 1, 0, String.valueOf(totalPartners));

	}

}
