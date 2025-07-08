package pageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FinancialCalculatorPage extends BasePage{
	
	public FinancialCalculatorPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//*[@class='cal-box ']//label")
	List<WebElement> calculatorsList;
	
	@FindBy(xpath="//*[@class='calculaor_list']/li[8]/a")
	WebElement SavingCalculatorBtn;
	
	
	public String getPageTitle() {
		String title = driver.getTitle();
		System.out.println("FinacialCalculator Page Title : "+title);
		return title;
	}
	
	public String verifyPageTitle(String expectedTitle) {
		boolean status = getPageTitle().equals(expectedTitle);
		String result = "";
		if(status)
			result = "PASS";
		else
			result = "FAIL";
		System.out.println("Page title status: "+result);
		return result;
		
	}
	
	public int getCountOfCalculators() {
		int totalCalculators = calculatorsList.size();
		System.out.println("Total number of calculators :"+totalCalculators);
		return totalCalculators;
	}
	
	public List<String> getCalculatorsList(){
		List<String> calculatorNames = new ArrayList<String>();
		
		for(WebElement ele : calculatorsList) {
			calculatorNames.add(ele.getText());
			System.out.println(ele.getText());
		}
		return calculatorNames;
	}
	
	public void clickSavingCalBtn() {
		js.executeScript("arguments[0].scrollIntoView(true);", SavingCalculatorBtn);
	    js.executeScript("arguments[0].click()", SavingCalculatorBtn);
	    System.out.println("Clicked on saving button");
	}

}
