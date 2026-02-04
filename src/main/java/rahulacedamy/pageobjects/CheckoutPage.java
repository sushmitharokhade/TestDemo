package rahulacedamy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulacedamy.AbstractComponents.AbstractComponet;

public class CheckoutPage extends AbstractComponet {
	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//div[@class='form-group']")
	WebElement Checkout;

	@FindBy(xpath = "//a[text()='Place Order ']")
	WebElement placeorder;

	@FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
	WebElement selectcountry;

	By resukt = By.cssSelector(".ta-results");

	public void selectCountry(String countryName) {
		Actions a = new Actions(driver);
		a.sendKeys(Checkout, countryName).build().perform();
		waitforElementToappear(By.cssSelector(".ta-results"));
		selectcountry.click();

	}

	public ConfirmationMessage submitOrder() {
		placeorder.click();
		ConfirmationMessage Confirmation = new ConfirmationMessage(driver);
		return Confirmation;
	}
}
