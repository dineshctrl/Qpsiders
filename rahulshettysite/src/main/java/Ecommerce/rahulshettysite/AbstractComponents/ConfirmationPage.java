package Ecommerce.rahulshettysite.AbstractComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmationPage extends AbstarctComponents {

	public ConfirmationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);	
}

@FindBy (css = ".hero-primary")
WebElement confirmMessage;

public String getConfirmationMessage() {
	
	return confirmMessage.getText();

}

}
