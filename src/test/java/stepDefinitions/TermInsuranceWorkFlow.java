package stepDefinitions;

import java.io.IOException;
import java.util.List;

import factory.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ExcelUtil;
import utilities.ScreenShot;

public class TermInsuranceWorkFlow {

	@When("user hover over the Insurance Products")
	public void user_hover_over_the_insurance_products() throws IOException {
		BaseClass.getLogger().info("Go to Insurance Product --> Get list of Term Insurance options");
		BaseStep.homePageObject.hoverTermInsuranceMenu();
		ScreenShot.screenShotTC(BaseClass.getDriver(), "TermInsuranceOptions");
	}

	@Then("user should retrieve all menu items listed under Term Insurance and print count")
	public void user_should_retrieve_all_menu_items_listed_under_term_insurance_and_print_count() {
		BaseClass.getLogger().info("Count the list options --> Display list");
		int totalOptions = BaseStep.homePageObject.getCountOfTermInsuranceOptions();
		ExcelUtil.writeDataIntoExcel("TermInsurance", 1, 0, String.valueOf(totalOptions));
	}

	@Then("user display the list of Term Insurance menu items")
	public void user_display_the_list_of_term_insurance_menu_items() throws IOException {
		BaseClass.getLogger().info("Print the term Insurance options");
		ScreenShot.screenShotTC(BaseClass.getDriver(), "TermIsuranceOptions");
		
		List<String> termInsuranceOptions = BaseStep.homePageObject.getTermInsuranceOptionsList();
		int r=1;
		for(String option: termInsuranceOptions) {
			ExcelUtil.writeDataIntoExcel("TermInsurance", r++, 1, option);
		}
	}
}
