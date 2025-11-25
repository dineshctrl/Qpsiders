package Ecommerce.rahulshettysite;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String productName = "ZARA COAT 3";
		
		WebDriverManager.firefoxdriver().setup();
	//	System.setProperty("webdriver.chrome.driver", "C:\\Users\\dinesbku\\Desktop\\Java programs\\rahulshettysite\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://rahulshettyacademy.com/client");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("userEmail")).sendKeys("dineshk@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Testing@123");
		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		//List of all products and finding ZARA COAT 3 product
		List<WebElement> products  = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod = products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		
		//Clicking on Add to cart button
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));

		
		
		//When we use this method it is getting more  time -performance issue
		//wait.until(ExpectedConditon.invisiblityof(By.cssSelector(".ng-animating")));
		
		//So we smartly handle the performance issue using the locator with driver
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		
		//Adding another product to cart
		driver.findElement(By.xpath("(//button[@class='btn w-10 rounded'])[2]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

		
		// Go to Cart
		driver.findElement(By.cssSelector("[routerlink*='/dashboard/cart']")).click();
		
		//In list of cart item in cart checking the ZARA COAT 3 is matched.
		List<WebElement> cartproducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartproducts.stream().anyMatch(cartproduct->
		cartproduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		
		//Checkout
		
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		
		//Dropdown
		Actions a = new Actions(driver);
		//driver.findElement(By.cssSelector("input[placeholder='Select Country']")).click();
		a.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")) , "india").build().perform();
		
		//Selecting india from Drop down
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("//button[contains(@class, 'ta-item')][2]")).click();
		
		//Place order
		driver.findElement(By.cssSelector(".btnn")).click();
		
		//Order confirm
		String confirmessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmessage.equalsIgnoreCase("Thankyou for the order."));
		driver.close();
		
		
		

		
		
		
		
		
		
		
		

	}

}
