package StepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageObjects.DealsPageObject;
import PageObjects.LandingPageObject;
import PageObjects.PageObjectManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.TestContextSetup;

public class DealsPage {
	
	
	public String productName2;
	TestContextSetup testContextsetup;
	PageObjectManager pageObjectManager;
	
	public DealsPage(TestContextSetup testContextsetup) {
		this.testContextsetup = testContextsetup;
	}
	
	
		
	    
	
	@Then("^User searched for same Shortname (.+) in offers page$")
	public void user_searched_for_same_shortname_in_offers_page_to_check_if_product_exists(String shortName) throws InterruptedException {
		switchToOfferPage();
		
		//DealsPageObject dealsPageObject = new DealsPageObject(testContextsetup.driver);
		DealsPageObject dealsPageObject = testContextsetup.pageObjectManager.getDealsPage();
		dealsPageObject.searchItem(shortName);
				
		//testContextsetup.driver.findElement(By.xpath("//input[@id='search-field']")).sendKeys(shortName);
		Thread.sleep(2000);
		//productName2 = testContextsetup.driver.findElement(By.xpath("//tr/td[1]")).getText();
		productName2 = dealsPageObject.getProductName();
		System.out.println("2nd commit by American user");
	}
	
	public void switchToOfferPage() {
		/*LandingPageObject landingPage = new LandingPageObject(testContextsetup.driver);
		landingPage.getdealsPage();*/
		
		// above 2 lines --> for creating common class to create objects, we used page object manager class.
		// But still we ended creating object for pageObjectmanager.
		
		//pageObjectManager = new PageObjectManager(testContextsetup.driver);
		
		
		//LandingPageObject landingpage = pageObjectManager.getLandingPage();
		LandingPageObject landingpage = testContextsetup.pageObjectManager.getLandingPage();
		
		landingpage.getdealsPage(); 
		
		//below is generic code and using driver
		
		/*Set<String> windows = testContextsetup.driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		String parentId = it.next();
		String childId = it.next();
		testContextsetup.driver.switchTo().window(childId); */
		
		testContextsetup.genericUtils.SwitchWindowToChild();
	}
	
	@Then("Validate product name in offers page matches with Landing page")
	public void validate_product_name() {
		Assert.assertEquals(testContextsetup.productName, productName2);
	}

}
