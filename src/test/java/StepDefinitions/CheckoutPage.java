package StepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageObjects.CheckoutPageObject;
import PageObjects.LandingPageObject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.TestContextSetup;

public class CheckoutPage {
	
	
	public String productName;
	public CheckoutPageObject checkoutPage;
	
	TestContextSetup testContextsetup;
	
	public CheckoutPage(TestContextSetup testContextsetup) {
		this.testContextsetup = testContextsetup;
		this.checkoutPage = testContextsetup.pageObjectManager.getCheckoutPage();
	}
	
	@Then("^User proceeds to checkout and validate the (.+) items in checkout page$")
	public void user_proceeds_to_checkout_and_validate(String name ) throws InterruptedException {
		checkoutPage.checkOutItems();
		//Thread.sleep(2000);
		Assert.assertTrue(checkoutPage.getProductOnCheckOutPage().contains(name));
		System.out.println("CheckOut successfull");
		
	}
	
	@Then("Verify user has ability to enter promo code and place the order")
	public void Verify_user_has_ability_to_enter_promo_code_and_place_the_order(){
		//this checkoutPagr can be used in above method as well. so this object creation can be done at constructor level to avoid duplicate obj creation
		// checkoutPage = testContextsetup.pageObjectManager.getCheckoutPage();
		Assert.assertTrue(checkoutPage.VerifyPromoBtn());
		Assert.assertTrue(checkoutPage.VerifyPlaceOrder());
	    

	}
	
}
