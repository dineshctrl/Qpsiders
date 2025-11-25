package Ecommerce.rahulshettysite.AbstractComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends AbstarctComponents{
	
	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "input[placeholder='Select Country']")
	WebElement country;
	
	@FindBy (xpath = "//button[contains(@class, 'ta-item')][2]")
	WebElement SelectCountry;
	
	@FindBy (css = ".action__submit")
	WebElement submit;
	
	By results = (By.cssSelector(".ta-results"));
	
	public void SelectCountry(String countryname) {
		
		Actions a = new Actions(driver);
		a.sendKeys(country,countryname).build().perform();
		waitForElementToAppear(results);
		SelectCountry.click();
		
	}
	
	public ConfirmationPage submitOrder() {
		
		submit.click();
		return new ConfirmationPage(driver);
	}
	
	

}
