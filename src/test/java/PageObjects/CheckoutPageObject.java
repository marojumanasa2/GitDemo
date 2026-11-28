package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPageObject {
	
	public WebDriver driver;
	
	public  CheckoutPageObject(WebDriver driver) {
		this.driver= driver;
	}
	
	By cartBag = By.cssSelector("[alt='Cart']");
	By checkOutButton = By.xpath("//button[contains(text(), 'PROCEED TO CHECKOUT')]");
	By promoBtn = By.cssSelector(".promoBtn");
	By placeOrder = By.xpath("//button[contains(text(), 'Place Order')]");
	By checkOutprodName = By.xpath("//table[@id='productCartTables']//p[@class='product-name']");
	
	public void checkOutItems()
	{
		driver.findElement(cartBag).click();
		driver.findElement(checkOutButton).click();	
		
	}

	
	public Boolean VerifyPromoBtn()
	{
		return driver.findElement(promoBtn).isDisplayed();
		
	}
	
	public Boolean VerifyPlaceOrder()
	{
		return driver.findElement(placeOrder).isDisplayed();
		
	}
	
	public String getProductOnCheckOutPage()
	{
		return driver.findElement(checkOutprodName).getText().split("-")[0].trim();
	}
}
