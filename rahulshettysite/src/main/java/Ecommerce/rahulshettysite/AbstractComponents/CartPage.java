package Ecommerce.rahulshettysite.AbstractComponents;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends AbstarctComponents{
	
	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (css = ".cartSection h3")
	List<WebElement> cartproducts;
	
	@FindBy (css = ".totalRow button")
	WebElement checkoutEle;
	
	public Boolean verifyProductDisplay(String productName) {
		
		Boolean match = cartproducts.stream().anyMatch(cartproduct->
		cartproduct.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	public CheckoutPage goToCheckOut() {
		
		//checkoutEle.click();
		Actions actions = new Actions(driver);
		actions.moveToElement(checkoutEle).click().build().perform();
		return new CheckoutPage(driver);

	}
	

}
