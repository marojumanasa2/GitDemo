package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DealsPageObject {

public WebDriver driver;
	
	public DealsPageObject(WebDriver driver) {
		this.driver= driver;
	}
	
	public By search = By.xpath("//input[@id='search-field']");
	public By ProductName = By.xpath("//tr/td[1]");
	
	public void searchItem(String name) {
		driver.findElement(search).sendKeys(name);
	}
	
	public String getProductName() {
		return driver.findElement(ProductName).getText();
	}
}
