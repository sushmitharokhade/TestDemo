package rahulacedamy.AbstractComponents;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulacedamy.pageobjects.CartPage;
import rahulacedamy.pageobjects.OrderPage;

public class AbstractComponet {
	WebDriver driver;

	public AbstractComponet(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//button[contains(@class,'btn-custom')])[3]")
	WebElement cart;

	@FindBy(xpath = "(//button[contains(@class,'btn-custom')])[2]")
	WebElement order;
	
	@FindBy(xpath = "//tr/td[2]")
	private List<WebElement> productNames;

	public void waitforElementToappear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}

	public void waitforwebElementToappear(WebElement errormessage) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.visibilityOf(errormessage));
	}
	
	 public void waitForListToAppear(List<WebElement> orderList) {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        wait.until(ExpectedConditions.visibilityOfAllElements(orderList));
	    }
	public void waitforElementToDisapper(WebElement spinner) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.invisibilityOf(spinner));
	}

	public CartPage goTOCart() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		wait.until(ExpectedConditions.elementToBeClickable(cart));
		Thread.sleep(2000);
		cart.click();
		CartPage CartPage = new CartPage(driver);
		return CartPage;
	}

	public OrderPage goToOrder() throws InterruptedException {
	WebDriverWait wait = new  WebDriverWait(driver,Duration.ofSeconds(50));
		wait.until(ExpectedConditions.elementToBeClickable(order));
//		Thread.sleep(2000);
		order.click();
		OrderPage orderpage = new OrderPage(driver);
		return orderpage;

	}

	public void waitForCheckoutButton(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(findBy));
	}
//	public void clickElement(a, b)
//	{
//		return driver.findElement(a,b).click;
//	}
}
