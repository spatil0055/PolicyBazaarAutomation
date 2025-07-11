package stepDefinitions;

import java.io.IOException;

import factory.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.SignIn;
import utilities.ExcelUtil;
import utilities.ScreenShot;

public class SignInWorkFlow {

	SignIn signInObject;
	
	@When("user click on the Sign In")
	public void user_click_on_the_sign_in() {
		BaseClass.getLogger().info("Go to Sign In --> Enter Invalid Phone number");
		
		BaseStep.homePageObject.clickSignIn();
	}

	@When("user enter invalid phone number {string}")
	public void user_enter_invalid_phone_number(String string) {
		signInObject=new SignIn(BaseClass.getDriver());
	    signInObject.setPhoneNumber(string);
	}

	@When("user click on the Sign In button")
	public void user_click_on_the_sign_in_button() {
		signInObject.clickSignIn();
	}

	@Then("user should see an error message and display it")
	public void user_should_see_an_error_message_and_display_it() throws IOException {
		BaseClass.getLogger().info("Click on Sign In --> Get an error message");
		String errMsg=signInObject.getErrorMsg();
		ExcelUtil.writeDataIntoExcel("SignIn", 1, 2, errMsg);
		
		ScreenShot.screenShotTC(BaseClass.getDriver(), "SignIn Error");
		
		String actualMsg =ExcelUtil.readDataFromExcel("SignIn", 1, 1);
		ExcelUtil.writeDataIntoExcel("SignIn", 1, 3, signInObject.validateError(actualMsg));
	}
}
