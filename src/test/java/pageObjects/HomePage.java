package pageObjects;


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
	
	
	public void clickViewAllCalculators() {
		js.executeScript("arguments[0].scrollIntoView(true);", viewAllCalculators);
	    js.executeScript("arguments[0].click()", viewAllCalculators);
	    System.out.println("Clicked on view all calculators.");
	}
	
	
	
}
