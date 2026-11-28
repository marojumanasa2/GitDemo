package PageObjects;

import org.openqa.selenium.WebDriver;



public class PageObjectManager {
	
	public LandingPageObject landingPageObject;
	public WebDriver driver;
	public DealsPageObject dealsPageObject;
	public CheckoutPageObject checkoutPageObject;
	
	public PageObjectManager(WebDriver driver) {
		this.driver = driver;
	}

	public  LandingPageObject getLandingPage() {
		landingPageObject = new LandingPageObject(driver);
		return landingPageObject;
	}

	public DealsPageObject getDealsPage() {
		dealsPageObject = new DealsPageObject(driver);
		return dealsPageObject;
		
	}
	
	public CheckoutPageObject getCheckoutPage() {
		checkoutPageObject = new CheckoutPageObject(driver);
		return checkoutPageObject;
		
	}
}
