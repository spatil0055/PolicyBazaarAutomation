package stepDefinitions;

import java.util.List;

import org.junit.Assert;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.FinancialCalculatorPage;
import pageObjects.HomePage;
import pageObjects.SavingsCalculatorPage;

public class CalculatorWorkflowSteps {
	
	HomePage homePageObject;
	FinancialCalculatorPage calculatorPageObject;
	SavingsCalculatorPage savingPageObject;
	
	@Given("user navigate to the Policybazaar homepage")
	public void navigateToHomePage() {
	     homePageObject = new HomePage(BaseClass.getDriver());
	     System.out.println("-----------------------------");
	     System.out.println("Home page is opened.");
	}

	@When("user click on the View All Calculators link")
	public void clickOnViewAllCalculators() {
	     homePageObject.clickViewAllCalculators();
	     System.out.println("----------");
	     
	}

	@Then("user should be redirected to the Financial Tools and Calculators page")
	public void verifyCalculatorsPage() {
	     calculatorPageObject = new FinancialCalculatorPage(BaseClass.getDriver());
	     String actualTitle = calculatorPageObject.getPageTitle();
	     String desiredTitle = "Financial Tools and Calculators | PolicyBazaar";
	     boolean status = actualTitle.equals(desiredTitle);
	     System.out.println("Status: "+status);
	     //Assert.assertTrue(status);
	}

	@Then("user retrieve the list of available calculators")
	public void displayCountOfCalculators() {
	     int totalNumerOfCalculators = calculatorPageObject.getCountOfCalculators();
	}

	@Then("user display the list and the total number of calculators")
	public void displayAvailableCalculatorNames() {
	     List<String> calculatorsList = calculatorPageObject.getCalculatorsList();
	     
	}

	@When("user click on the Savings Calculator")
	public void clickOnSavingCalculator() {
	     calculatorPageObject.clickSavingCalBtn();
	     
	}

	@When("user enter dummy details like principal amount, interest rate, and duration")
	public void enterRequiredDetails() {
	     savingPageObject = new SavingsCalculatorPage(BaseClass.getDriver());
	     savingPageObject.setSavingGoal("1200000");
	     savingPageObject.setSavedAmt("12000");
	     savingPageObject.setRegualarAmt("12000");
	     savingPageObject.setRegularAmtType("Monthly");
	     savingPageObject.setSavingInterest("12");
	}

	@When("user click on the Calculate button")
	public void clickOnCalculate() {
	     savingPageObject.clickCalculateBtn();
	     
	}

	@Then("user should see the calculated savings result")
	public void validateTheResult() {
	     boolean status = savingPageObject.isResultDisplayed();
	     System.out.println("Result displayed: "+status);
	     //System.out.println(savingPageObject.getResult());
	     //Assert.assertTrue(status);
	}

	@Then("user display the result")
	public void displayResult() {
	     String result = savingPageObject.getResult();
	     
	     
	}


}
