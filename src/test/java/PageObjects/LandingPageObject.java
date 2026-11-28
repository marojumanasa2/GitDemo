package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPageObject {
	
	public WebDriver driver;
	
	public  LandingPageObject(WebDriver driver) {
		this.driver= driver;
	}
	
	public By search = By.xpath("//input[@type='search']");
	public By productName = By.xpath("//h4[@class='product-name']");
	public By dealsPage = By.linkText("Top Deals");
	public By increment = By.cssSelector("a.increment");
	public By addToCart = By.cssSelector(".product-action button");
	
	public void searchItem(String name) {
		driver.findElement(search).sendKeys(name);
	}
	
	public void getSearchText() {
		driver.findElement(search).getText();
	}
	
	public String getProductName() {
		return driver.findElement(productName).getText();
	}
	
	public void getdealsPage() {
		driver.findElement(dealsPage).click();
	}

	public String getTitleLandingPage() {
		return driver.getTitle();
	}
	
	public void incrementQuantity(int quantity) {
		int i = quantity-1;
		while(i>0) 
		{
			driver.findElement(increment);
			i--;
			
		}
	}
	
	public void addToCart()
	{
		driver.findElement(addToCart).click();
	}
}
