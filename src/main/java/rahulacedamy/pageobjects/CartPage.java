package rahulacedamy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulacedamy.AbstractComponents.AbstractComponet;

public class CartPage extends AbstractComponet {
	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//div[@class='cartSection']/h3")
	List<WebElement> cartProducts;

	@FindBy(css = ".totalRow button")
	WebElement Checkout;

	By checkoutbutt = By.cssSelector(".totalRow button");

	public boolean verifyProductfromCart(String productName) {
		boolean match = cartProducts.stream()
				.anyMatch(cartproduct -> cartproduct.getText().equalsIgnoreCase(productName));
		return match;
	}

	public CheckoutPage Checkout() {
		waitForCheckoutButton(checkoutbutt);
		Checkout.click();
		CheckoutPage CheckoutPage = new CheckoutPage(driver);
		return CheckoutPage;
	}

}
