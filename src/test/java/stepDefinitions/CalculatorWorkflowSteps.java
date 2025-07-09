package stepDefinitions;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import factory.BaseClass;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.FinancialCalculatorPage;
import pageObjects.HomePage;
import pageObjects.SavingsCalculatorPage;
import utilities.ExcelUtil;
import utilities.ScreenShot;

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
		BaseClass.getLogger().info("Goto my Calculator section-->Click on View all Calculators.");
		homePageObject.clickViewAllCalculators();
		System.out.println("----------");

	}

	@Then("user should be redirected to the Financial Tools and Calculators page")
	public void verifyCalculatorsPage() {
		calculatorPageObject = new FinancialCalculatorPage(BaseClass.getDriver());
		
		BaseClass.getLogger().info("Validate the Financial calculator page title.");
		
		String expectedTitle = ExcelUtil.readDataFromExcel("Calculators", 1, 0);
		String actualTitle = calculatorPageObject.getPageTitle();
		ExcelUtil.writeDataIntoExcel("Calculators", 1, 1, actualTitle);

		String status = calculatorPageObject.verifyPageTitle(expectedTitle);
		ExcelUtil.writeDataIntoExcel("Calculators", 1, 2, status);
		// Assert.assertTrue(status);
	}

	@Then("user retrieve the list of available calculators and the total number of calculators")
	public void displayCountOfCalculators() {
		BaseClass.getLogger().info("Display count and list of available calculators");
		int totalNumerOfCalculators = calculatorPageObject.getCountOfCalculators();
		ExcelUtil.writeDataIntoExcel("Calculators", 5, 0, String.valueOf(totalNumerOfCalculators));
	}

	@Then("user display the list")
	public void displayAvailableCalculatorNames() {
		List<String> calculatorsList = calculatorPageObject.getCalculatorsList();
		int r = 5;
		for (String name : calculatorsList) {
			ExcelUtil.writeDataIntoExcel("Calculators", r++, 1, name);
		}

	}

	@When("user click on the Savings Calculator")
	public void clickOnSavingCalculator() {
		BaseClass.getLogger().info("Click on Savings calculator.");
		calculatorPageObject.clickSavingCalBtn();

	}

	@When("user enters the below details")
	public void enterRequiredDetails(DataTable dataTable) {
		BaseClass.getLogger().info("Fill all the required results --> click on calculate.");
		Map<String, String> dataMap = dataTable.asMap(String.class, String.class);

		savingPageObject = new SavingsCalculatorPage(BaseClass.getDriver());

		savingPageObject.setSavingGoal(dataMap.get("SavingGoal"));
		savingPageObject.setSavedAmt(dataMap.get("SavedAmt"));
		savingPageObject.setRegualarAmt(dataMap.get("RegularAmt"));
		savingPageObject.setRegularAmtType(dataMap.get("AmtType"));
		savingPageObject.setSavingInterest(dataMap.get("SavingInterest"));
	}

	@When("user click on the Calculate button")
	public void clickOnCalculate() {
		savingPageObject.clickCalculateBtn();

	}

	@Then("user should see the calculated savings result")
	public void validateTheResult() throws IOException {
		String status = savingPageObject.isResultDisplayed();
		ExcelUtil.writeDataIntoExcel("Calculators", 6, 8, status);
		System.out.println("Result displayed: " + status);
		ScreenShot.screenShotTC(BaseClass.getDriver(), "CalculatorResult");
		// System.out.println(savingPageObject.getResult());
		// Assert.assertTrue(status);
	}

	@Then("user display the result")
	public void displayResult() {
		BaseClass.getLogger().info("Display the calculated results.");
		String result = savingPageObject.getResult();
		ExcelUtil.writeDataIntoExcel("Calculators", 6, 9, result);

	}

}
