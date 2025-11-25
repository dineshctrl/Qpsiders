package Ecommerce.rahulshettysite;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Ecommerce.rahulshettysite.AbstractComponents.AbstarctComponents;
import Ecommerce.rahulshettysite.AbstractComponents.CartPage;
import Ecommerce.rahulshettysite.AbstractComponents.CheckoutPage;
import Ecommerce.rahulshettysite.AbstractComponents.ConfirmationPage;
import Ecommerce.rahulshettysite.pageobjects.LandingPage;
import Ecommerce.rahulshettysite.pageobjects.ProductCatalog;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogExporter;

public class SubmitOrderTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		String productName = "ZARA COAT 3";
		
		WebDriverManager.firefoxdriver().setup();
	//	System.setProperty("webdriver.chrome.driver", "C:\\Users\\dinesbku\\Desktop\\Java programs\\rahulshettysite\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().window().setSize(new Dimension(1280, 1024));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		LandingPage landingpage = new LandingPage(driver);
		landingpage.goTo();
		ProductCatalog productcatalog = landingpage.loginApplication("dineshk@gmail.com", "Testing@123");
		
		//ProductCatalog productcatalog = new ProductCatalog(driver);
		List<WebElement> products = productcatalog.getProductList();
		productcatalog.addProductToCart(productName);
		productcatalog.addAnotherProductToCart();
		CartPage cartpage = productcatalog.goToCartPage();
				
		//In list of cart item in cart checking the ZARA COAT 3 is matched.
		Boolean match = cartpage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartpage.goToCheckOut();	
		checkoutpage.SelectCountry("india");
		ConfirmationPage confirmationpage = checkoutpage.submitOrder();
		
		//Order confirm
		String confirmessage = confirmationpage.getConfirmationMessage();
		System.out.println(confirmessage);
		Assert.assertTrue(confirmessage.equalsIgnoreCase("Thankyou for the order."));
		driver.close();
		
		
		

		
		
		
		
		
		
		
		

	}

}
