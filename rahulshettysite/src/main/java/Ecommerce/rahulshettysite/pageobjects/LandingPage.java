package Ecommerce.rahulshettysite.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Ecommerce.rahulshettysite.AbstractComponents.AbstarctComponents;

public class LandingPage extends AbstarctComponents {
	
	WebDriver driver;
	
	public LandingPage (WebDriver driver) {
		
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id= "userEmail")
	WebElement emailEle;
	
	@FindBy(id= "userPassword")
	WebElement passEle;
	
	@FindBy(id= "login")
	WebElement submit;
	
	
	public void goTo() {
		
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	public ProductCatalog loginApplication (String email, String password) {
		
		emailEle.sendKeys(email);
		passEle.sendKeys(password);
		submit.click();
		return new ProductCatalog(driver);
		
	}
	

}
