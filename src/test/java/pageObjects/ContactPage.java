package pageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage extends BasePage {

	public ContactPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this); // Initialize elements
	}

	@FindBy(xpath = "//div[@class='link-section']/div[4]/ul/li[6]/a")
	WebElement ContactBtn;

	@FindBy(xpath = "//div[@class='office_address']/div[3]/div/button")
	List<WebElement> statesList;

	public String getContactPageTitle() {
		String title = driver.getTitle();
		System.out.println("Contact Page Title : " + title);
		return title;
	}
	
	public String validateContactPageTitle(String expectedTitle) {
		String actualTitle = driver.getTitle();
		if(actualTitle.contains(expectedTitle))
			return "PASS";
		return "FAIL";
	}
	
	public List<String> getStateNames() {
		System.out.println("Total states: " + statesList.size());
		List<String> textList = new ArrayList<>();

		for (WebElement element : statesList) {
			textList.add(element.getText());
		}
		return textList;
	}

	public int displayStatesAndReturnCount() {

		for (WebElement element : statesList) {
			System.out.println(element.getText());
		}
		return statesList.size();

	}

}
