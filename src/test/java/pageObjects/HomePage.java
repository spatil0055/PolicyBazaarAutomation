package pageObjects;


import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	//Elements
	@FindBy(xpath="//div[@class='view-all-wrapper']/a")
	WebElement viewAllCalculators;
	
	@FindBy(xpath="//*[@class='main-container']/div[2]/section/div[4]/a")
	WebElement carInsurance;
	
	@FindBy(xpath="//div[@class='ruby-menu-demo-header ']/div/ul/li[2]/a")
	WebElement healthInsurance;
	
	@FindBy(xpath="//div[@class='ruby-col-3 hidden-md'][2]/ul/li")
	List<WebElement> healthOptions; 
	
	public void clickViewAllCalculators() {
		js.executeScript("arguments[0].scrollIntoView(true);", viewAllCalculators);
	    js.executeScript("arguments[0].click()", viewAllCalculators);
	    System.out.println("Clicked on view all calculators.");
	}
	
	public void clickCarInsurance() {
		carInsurance.click();
		System.out.println("Clicked on Car Insurance.");
	}
	
	public void hoverHealInsuranceMenu() {
		action.moveToElement(healthInsurance).perform();
		System.out.println("Hover on the Health Insurance Menu");
	}
	
	public int getCountOfHealthInsuranceOptions() {
		int totalCount = healthOptions.size();
		System.out.println("Total available health Insurance Options are: "+ totalCount);
		return totalCount;
	}
	
	public List<String> getHealthInsuranceOptionsList(){
		List<String> options = new ArrayList<>();
		System.out.println("List of available health Insurance options are ");
		for(WebElement ele: healthOptions) {
			System.out.println(ele.getText());
			options.add(ele.getText());
		}
		return options;
	}
	
	
}
