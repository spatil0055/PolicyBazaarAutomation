package stepDefinitions;

import java.io.IOException;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ExcelUtil;
import utilities.ScreenShot;

public class YoutubeLinkWorkFlow {
    

    @When("user scroll down to the bottom of the page")
    public void i_scroll_down_to_the_bottom_of_the_page() {
        BaseStep.homePageObject.scrollToBottom();
        
    }

    @When("user click on the YouTube icon under Follow us")
    public void i_click_on_the_you_tube_icon_under_follow_us() {
        BaseStep.homePageObject.clickOnYtIcon();
        
		BaseClass.getLogger().info("Clicked on the YT Icon Successfully");

    }

    @Then("a new browser tab should open")
    public void a_new_browser_tab_should_open(){
        BaseStep.homePageObject.switchToYtPage();
        
    }

    @Then("the new tab should contain the Policybazaar YouTube channel")
    public void the_new_tab_should_contain_the_policybazaar_you_tube_channel() throws IOException {
        if (BaseStep.homePageObject.isCorrectChannel()) {
            System.out.println("Correct Channel");
            ExcelUtil.writeDataIntoExcel("Youtube", 1, 2, "Correct Channel Verified");
            ExcelUtil.writeDataIntoExcel("Youtube", 1, 3, "PASS");
    		BaseClass.getLogger().info("The Youtube page opened is of policy baazar");
    		ScreenShot.screenShotTC(BaseClass.getDriver(), "YouTubeChannelPage");

        } else {
            ExcelUtil.writeDataIntoExcel("Youtube", 1, 2, "Incorrect Channel or Verification Failed");
            ExcelUtil.writeDataIntoExcel("Youtube", 1, 3, "FAIL");
    		BaseClass.getLogger().info("The Youtube page opened is not of policy baazar");

        }
    }
}
