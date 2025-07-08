package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import utilities.WaitUtils;

public class SavingsCalculatorPage extends BasePage {

	public SavingsCalculatorPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="txtSavingGoal")
	WebElement savingGoal;
	
	@FindBy(id="txtAmount")
	WebElement txtAmt;
	
	@FindBy(id="txtSavings")
	WebElement txtSave;
	
	@FindBy(id="ddlSavings")
	WebElement txtSavingType;
	
	@FindBy(id="txtGrossInterestRate")
	WebElement txtSaveInterest;
	
	@FindBy(xpath="//*[@class='proceedmedi-block']/a")
	WebElement calculateBtn;
	
	@FindBy(id="//*[@id='result']//label")
	WebElement resultLabel;
	
	@FindBy(id="txtYear")
	WebElement resultYear;
	
	@FindBy(id="txtMonth")
	WebElement resultMonth;
	
	
	public String getSavingPageTitle() {
		String title = driver.getTitle();
		System.out.println("Saving Calculator Page Title : "+title);
		return title;
	}
	
	public void setSavingGoal(String goalAmt) {
	
		savingGoal.sendKeys(goalAmt);
		System.out.println("Set goal as :" + goalAmt);
	}
	
	public void setSavedAmt(String savedAmt) {
		js.executeScript("arguments[0].scrollIntoView(false);", txtAmt);
		txtAmt.sendKeys(savedAmt);
		System.out.println("Set your saved amount as :" + savedAmt);
	}
	
	public void setRegualarAmt(String regularAmt) {
		txtSave.sendKeys(regularAmt);
		System.out.println("Set regular saving amount as :" + regularAmt);
	}
	
	public void setRegularAmtType(String durationType) {
		Select select = new Select(txtSavingType);
		select.selectByVisibleText(durationType);
		System.out.println("Set regular saving type as :" + durationType);
	}
	
	public void setSavingInterest(String interest) {
		js.executeScript("arguments[0].value=arguments[1];", txtSaveInterest,interest);
	     System.out.println("Set saving interest as : " + interest);
	}
	
	public void clickCalculateBtn() {
		js.executeScript("arguments[0].click()", calculateBtn);
		System.out.println("Clicked Calulate Button");
	}
	
	public String isResultDisplayed() {
		if(resultMonth.isDisplayed())
			return "PASS";
		else
			return "FAIL";
	}
	
	public String getResult() {
		
		String result = resultYear.getDomProperty("value")+" " +resultMonth.getDomProperty("value");
		System.out.println("Result: "+result);
		return result;
	}
	
	

}
