package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utilities.WaitUtils;

public class SignIn extends BasePage {
	
	public SignIn(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="(//*[@class='input-block']/div//input[contains(@id,'sign-mobile')])[2]")
	WebElement phnField;
	
	@FindBy(xpath="(//*[@class='btn-control-block']/a/span)[2]")
	WebElement signInBtn;
	
	@FindBy(xpath="(//*[@class='input-block']/span)[2]")
	WebElement errMsg;
	
	public void setPhoneNumber(String phone) {
		phnField.sendKeys(phone);
		System.out.println(phone +" number is set.");
	}
	
	public void clickSignIn() {
		js.executeScript("arguments[0].click()", signInBtn);
		System.out.println("Clicked sign in");
	}
	
	public String getErrorMsg() {
		System.out.println("Error!! "+errMsg.getText());
		return errMsg.getText();
	}
	
	public String validateError(String expectedMsg) {
		String actualMsg = errMsg.getText();
		if(expectedMsg.equalsIgnoreCase(actualMsg))
			return "PASS";
		return "FAIL";
	}
}
