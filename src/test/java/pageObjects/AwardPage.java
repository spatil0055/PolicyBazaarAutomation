package pageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AwardPage extends BasePage{
	
	public AwardPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//div[@class='faqDetails-accordion']/details[1]")
	WebElement awardListSection;
	
	@FindBy(xpath="//div[@class='faqDetails-accordion']/details[1]/div/ul/li")
	List<WebElement> awardList;
	
	public String awardPageTitle() {
		String title=driver.getTitle();
		return title;
	}
	public void hoverToAwardListSection() {
		action.moveToElement(awardListSection).perform();
	}
	
	public int getCountOfAwards() {
		int awardCount = awardList.size();
		System.out.println("Total Number of Awards are: "+ awardCount);
		return awardCount;
	}
	
	public List<String> getAwardList(){
		List<String> li = new ArrayList<>();
		System.out.println("List of Awards are ");
		for(WebElement ele: awardList) {
			System.out.println(ele.getText());
			li.add(ele.getText());
		}
		return li;
	}
	
}
