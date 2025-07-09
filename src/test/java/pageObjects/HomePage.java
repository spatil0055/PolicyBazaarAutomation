package pageObjects;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import utilities.WaitUtils;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}

	// Elements
	@FindBy(xpath = "//div[@class='view-all-wrapper']/a")
	WebElement viewAllCalculators;

	@FindBy(xpath = "//*[@class='main-container']/div[2]/section/div[4]/a")
	WebElement carInsurance;

	@FindBy(xpath = "//div[@class='ruby-menu-demo-header ']/div/ul/li[2]/a")
	WebElement healthInsurance;
<<<<<<< HEAD

	@FindBy(xpath = "//div[@class='ruby-col-3 hidden-md'][2]/ul/li")
	List<WebElement> healthOptions;

	@FindBy(xpath = "//div[@class='link-section']/div[4]/ul/li[6]/a")
	WebElement ContactPage;

	@FindBy(xpath = "//section[@class='ourpartner']")
	WebElement OurPartner;

	@FindBy(xpath = "//section[@class='ourpartner']/div/div/div/div/div[2]/a")
	List<WebElement> PartnerList;

=======
	
	@FindBy(xpath="//div[@class='ruby-row']/div[3]/ul/li")
	List<WebElement> healthOptions; 
	
>>>>>>> f00bec9d086d179fcbe1cae0e0eed6f3e8d70f15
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
		System.out.println("Total available health Insurance Options are: " + totalCount);
		return totalCount;
	}

	public List<String> getHealthInsuranceOptionsList() {
		List<String> options = new ArrayList<>();
		System.out.println("List of available health Insurance options are ");
		for (WebElement ele : healthOptions) {
			System.out.println(ele.getText());
			options.add(ele.getText());
		}
		return options;
	}

	public void scrollToBottom() {
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		System.out.println("Scrolled to bottom of the page.");
	}

	public void navigateToContactPage() {
		// TODO Auto-generated method stub
		WaitUtils.waitForVisibility(driver, ContactPage, 10);
		js.executeScript("arguments[0].click()", ContactPage);
	}

	public void navigateToOurPartners() {
		action.moveToElement(OurPartner);
	}

	public List<String> listOfPartners() {
		List<String> textList = PartnerList.stream().map(element -> element.getAttribute("title"))
				.collect(Collectors.toList());
		return textList;

	}

	public int displayListOfPartners() {
		System.out.println("Number of Partners are: " + PartnerList.size() + " and is stored in a list");
		System.out.println("Below is the list of partners: ");
		List<String> textList = PartnerList.stream().map(element -> element.getAttribute("title"))
				.collect(Collectors.toList());
		for (String ele : textList) {

			if (!ele.isEmpty())
				System.out.println(ele);
			else
				System.out.println("Title is not present");

		}
		return textList.size();

	}
}