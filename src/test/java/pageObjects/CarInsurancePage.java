package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CarInsurancePage extends BasePage {

	public CarInsurancePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//*[@class='main-container']/div[2]/section/div[4]/a")
	WebElement carInsurance;
	
	@FindBy(xpath="//div[@class='headingV3 fontNormal']/span")
	WebElement clickHere;
	
	@FindBy(xpath="//div[@class='dropdown']/input")
	WebElement cityField;
	
	@FindBy(xpath="//div[@class='options open']/div")
	WebElement cityOption;
	
	@FindBy(xpath="//input[@placeholder='Search Car Make']")
	WebElement carBrandField;
	
	@FindBy(xpath="//div[@class='options open']/div")
	WebElement carOption;
	
	@FindBy(xpath = "//div[@class='carFuelWrap']/div/ul/li[3]")
	WebElement FuelTypeSelect;
	
	@FindBy(xpath="//input[@id='name-form-control']")
	WebElement nameField;
	
	@FindBy(xpath="//input[@id='mobile-form-control']")
	WebElement mobileNumberField;
	
	@FindBy(xpath="//div[@class='errorMsg']")
	WebElement errMsg;
	
	public void navigateToCarInsurance() {
		carInsurance.click();
		System.out.println("Navigated to car Insurance");
	}
	
	public void continueWithouCarNumber() {
		clickHere.click();
		System.out.println("Navigated to new car options without car numeber");
	}
	
	public void setCity(String city) {
		cityField.sendKeys(city);
		cityOption.click();
		System.out.println(city+" is selected");
	}
	
	public void setCarBrand(String carBrand) {
		carBrandField.sendKeys(carBrand);
		carOption.click();
		System.out.println(carBrand+" is selected");
	}
	
	public void setFuelType(String fuelType) {
		FuelTypeSelect.click();
		System.out.println(fuelType+" is selected");
	}
	
	public void setName(String name) {
		nameField.sendKeys(name);
		System.out.println(name+" is passed in name field");
	}
	
	public void setMobileNumber(String mobileNumber) {
		mobileNumberField.sendKeys(mobileNumber);
		System.out.println(mobileNumber+" is passed in mobile number field");
	}
	
	public String validateErrorMessage() {
		String expectedError = "Enter a valid mobile number";
		String actualError = errMsg.getText();
		if(actualError.equals(expectedError)) {
			System.out.println("Error validations: PASS");
			return "PASS";
		}
		System.out.println("Error validations: FAIL");
		return "FAIL";
	}
	
	public String getErrorMsg() {
		String errMessage = errMsg.getText();
		System.out.println("Error message: "+errMessage);
		return errMessage;
	}
	

}
