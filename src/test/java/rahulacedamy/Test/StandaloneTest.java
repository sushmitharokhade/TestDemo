package rahulacedamy.Test;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import rahulacedamy.pageobjects.Landingpage;

public class StandaloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
			String productname="IPHONE 13 PRO";
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().window().maximize();
		Landingpage landingpage= new Landingpage(driver);
		driver.findElement(By.id("userEmail")).sendKeys("sushmitha.r@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Sush@1994");
		driver.findElement(By.id("login")).click();
		
		
		//list of products in application with wait
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class, 'mb-3')]")));
		
		
		List<WebElement> products= driver.findElements(By.xpath("//div[contains(@class, 'mb-3')]"));
		
		for(WebElement product:products)
		{
			String name=product.getText();
			System.out.println(name);
		}
		//find the particular product
		WebElement prod= products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst().orElse(null);

		Thread.sleep(4000);
//System.out.println(prod.getText());
		//Tap on particular product
		prod.findElement(By.xpath(".//button[contains(text(),'Add To Cart')]")).click();
		
			
		//item added to card validation message
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
	//for loader wait
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-tns-c11-3")));
		
		//click on cart
	driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
	
	//verify cart contain same product
	List<WebElement> cartprod= driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
	boolean match=cartprod.stream().anyMatch(cartproduct->
	cartproduct.getText().equalsIgnoreCase(productname));
	Assert.assertTrue(match);
	
	Thread.sleep(3000);
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(0,350)", "");
	
	
	//wait to find checkout button and click
	wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".totalRow button")));
    
 WebElement checkout= driver.findElement(By.cssSelector(".totalRow button"));
 checkout.click();
 
//	driver.findElement(By.cssSelector(".totalRow button")).click();
	//enter India
	Actions action=new Actions(driver);
	action.sendKeys(driver.findElement(By.xpath("//div[@class='form-group']")), "India").build().perform();	
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ng-star-inserted")));
	driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
driver.findElement(By.xpath("//a[text()='Place Order ']")).click();
String confirmation= driver.findElement(By.xpath("//h1[@class='hero-primary']")).getText();
boolean comfirmmsg=confirmation.equalsIgnoreCase("Thankyou for the order.");
Assert.assertTrue(comfirmmsg);
		driver.quit();
	}

}
