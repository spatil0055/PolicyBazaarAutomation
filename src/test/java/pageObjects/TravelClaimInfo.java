package pageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TravelClaimInfo extends BasePage{
	public TravelClaimInfo(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//a[@id='productbox_3']")
	WebElement travelSection;
	
	@FindBy(xpath="//*[@id='claim_tab1C']/ul/li/strong")
	List<WebElement> processList;
	
	@FindBy(xpath="//div[@class='checkListDocument']/div/div/ul/li")
	List<WebElement> docCheckList;
	
	public void clickTravelClaim() {
		travelSection.click();
	}
	
	public List<String> getProcessList(){
		List<String> processes = new ArrayList<>();
		System.out.println("The process flow is as: ");
		for(WebElement ele: processList) {
			System.out.println(ele.getText());
			processes.add(ele.getText());
		}
		return processes;
	}
	
	public List<String> getDocChecklist(){
		List<String> checkList = new ArrayList<>();
		System.out.println("Documents Required are: ");
		for(WebElement ele: docCheckList) {
			System.out.println(ele.getText());
			checkList.add(ele.getText());
		}
		return checkList;
	}
	
}
