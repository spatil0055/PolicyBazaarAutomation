package pageObjects;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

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

	@FindBy(xpath = "//div[@class='link-section']/div[4]/ul/li[6]/a")
	WebElement ContactPage;

	@FindBy(xpath = "//section[@class='ourpartner']")
	WebElement OurPartner;

	@FindBy(xpath = "//section[@class='ourpartner']/div/div/div/div/div[2]/a")
	List<WebElement> PartnerList;

	
	@FindBy(xpath="//div[@class='ruby-row']/div[3]/ul/li")
	List<WebElement> healthOptions; 
	
	@FindBy(xpath="//div[@class='link-section']/div[3]/ul/li[5]/a")
	WebElement awardSection; 
	
	@FindBy(xpath="//div[@class='ruby-menu-demo-header ']/div/ul/li[4]/a")
	WebElement claimInfo;
	
	@FindBy(xpath="//div[@class='ruby-menu-demo-header ']/div/ul/li[4]/ul/li[3]")
	WebElement claimSection;
	
	@FindBy(xpath = "//div[@class='ruby-menu-demo-header ']/div/ul/li[2]/a")
	WebElement termInsurance;
	
	@FindBy(xpath="//div[@class='ruby-col-3']/ul[1]/li")
	List<WebElement> termOptions;
	
	@FindBy(xpath="//div[@class='policywarp']/div[2]/div/ul/li[8]/a")
	WebElement signInBtn;
	
	@FindBy(xpath="//div[@class='follows']//ul//li[4]/a")
	WebElement socialClass;

	public void clickViewAllCalculators() {
		js.executeScript("arguments[0].scrollIntoView(true);", viewAllCalculators);
		js.executeScript("arguments[0].click()", viewAllCalculators);
		System.out.println("Clicked on view all calculators.");
	}

	public void clickCarInsurance() {
		js.executeScript("arguments[0].click()", carInsurance);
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
		js.executeScript("arguments[0].scrollIntoView(true);", socialClass);	
		System.out.println("Scrolled to bottom of the page.");
	}

	public void navigateToContactPage() {
		// TODO Auto-generated method stub
		WaitUtils.waitForVisibility(driver, ContactPage, 10);
		js.executeScript("arguments[0].click()", ContactPage);
	}

	public void navigateToOurPartners() {
//		action.moveToElement(OurPartner);
		js.executeScript("arguments[0].scrollIntoView(true);", OurPartner);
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
	
	//SAKSHAM	
		public void clickAwardSection() {
			js.executeScript("arguments[0].scrollIntoView(true);", awardSection);
		    js.executeScript("arguments[0].click()", awardSection);
			System.out.println("Clicked on Award Link.");
		}
		
		public void hoverClaimSection() {
			action.moveToElement(claimInfo).perform();
		}
		
		public void clickClaimSection() {
			claimSection.click();
		}
		
		public void hoverTermInsuranceMenu() {
			action.moveToElement(termInsurance).perform();
			System.out.println("Hover on the Term Insurance Menu");
		}

		public int getCountOfTermInsuranceOptions() {
			int termCount = termOptions.size();
			System.out.println("Total available Term Insurance Options are: " + termCount);
			return termCount;
		}

		public List<String> getTermInsuranceOptionsList() {
			List<String> opt = new ArrayList<>();
			System.out.println("List of available Term Insurance options are ");
			for (WebElement ele : termOptions) {
				System.out.println(ele.getText());
				opt.add(ele.getText());
			}
			return opt;
		}
		
		public void clickSignIn() {
			signInBtn.click();
		}
	//SAKSHAM
		
		public void clickOnYtIcon() {
			WaitUtils.waitForVisibility(driver, socialClass, 10);
			js.executeScript("arguments[0].click()", socialClass);
			
		}
		
		public void switchToYtPage() {
			String curWin=driver.getWindowHandle();
			 Set<String> windHandles=driver.getWindowHandles();
		     for(String ele:windHandles) {
		    	 if(!ele.equals(curWin)) {
		    		 driver.switchTo().window(ele);
		    	 }
		     }
		}
		
		public boolean isCorrectChannel() {
		     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			 wait.until(dummydriver->!dummydriver.getTitle().isEmpty());//Thread.sleep(5000);
		     boolean Status=false;
		     if(driver.getTitle().equals("Policybazaar - YouTube")) {
		    	 Status=true;
		     }
		     return Status;
		}
}