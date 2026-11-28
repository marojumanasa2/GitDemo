package StepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageObjects.LandingPageObject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import utils.TestContextSetup;

public class VegStepDefinition {
	
	
	public String productName;
	
	TestContextSetup testContextsetup;
	LandingPageObject landingPageObject;
	
	public VegStepDefinition(TestContextSetup testContextsetup) {
		this.testContextsetup = testContextsetup;
		this.landingPageObject = testContextsetup.pageObjectManager.getLandingPage();
	}
	
	@Given("User is on Greenkart landing page")
	public void user_is_on_greenkart_landing_page() {
		
		/*testContextsetup.driver = new ChromeDriver();
		testContextsetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/"); */
		//Assert.assertTrue(landingPageObject.getTitleLandingPage().contains("rahul"));
	}
	
	@When("^User searched with Shortname (.+) and extracted the actual name of product$")
	public void user_searched_with_shortname_and_extracted_the_actual_name_of_product(String shortName) throws InterruptedException {
		//LandingPageObject landingPageObject = new LandingPageObject(testContextsetup.driver);
		//LandingPageObject landingPageObject = testContextsetup.pageObjectManager.getLandingPage();
		// above line can be added at constructor and before that add a public variable of that class type
		landingPageObject.searchItem(shortName);
		//testContextsetup.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
		Thread.sleep(2000);
		testContextsetup.productName = landingPageObject.getProductName().split("-")[0].trim();
		System.out.println(productName +"is present in homepage");
		
		}
	
	@When("Added {string} items of selected product to cart")
	public void Added_items_selected_product(String quantity)
	{
		landingPageObject.incrementQuantity(Integer.parseInt(quantity));
		landingPageObject.addToCart();
		System.out.println("Branch changes");
		System.out.println("Branch changes by Architect user 1");
	}
	
	
}
