package rahulacedamy.Test;
 
import java.io.IOException;
import java.time.Duration;
import java.util.List;
 
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
 
import rahulacedamy.TestComponents.BaseTest;
import rahulacedamy.pageobjects.CartPage;
import rahulacedamy.pageobjects.CheckoutPage;
import rahulacedamy.pageobjects.ConfirmationMessage;
import rahulacedamy.pageobjects.Landingpage;
import rahulacedamy.pageobjects.OrderPage;
import rahulacedamy.pageobjects.ProductCatalogue;
 
public class SubmitorderTest extends BaseTest{
 
String productName;
@Test(dataProvider="getToData",groups={"purchase"})
public void submitorder(String email, String password, String productName) throws IOException, InterruptedException
{
 
		
//		Landingpage landingpage= launchApplication();
		ProductCatalogue productscatalogue=landingpage.Loginapplication(email,password);
		
		List<WebElement> products = productscatalogue.getproductlist();
		productscatalogue.addProducttoCart(productName);
		
		CartPage CartPage =productscatalogue.goTOCart();
		
		boolean match = CartPage.verifyProductfromCart(productName);
		Assert.assertTrue(match);
 
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,400)", "");
 
		CheckoutPage CheckoutPage=CartPage.Checkout();
 
		
		CheckoutPage.selectCountry("india");
		ConfirmationMessage Confirmation=CheckoutPage.submitOrder();
 
		
 
		String confirmation = Confirmation.confirmationMessage();
		confirmation.equalsIgnoreCase("Thankyou for the order.");
		Assert.assertTrue(confirmation.equalsIgnoreCase("Thankyou for the order."));
 
		
	}
 
@Test(dependsOnMethods= {"submitorder"},dataProvider="getToData")
public void orderPage(String email, String password, String productName) throws InterruptedException
{
	ProductCatalogue productscatalogue=landingpage.Loginapplication(email, password);
	OrderPage orderpage=productscatalogue.goToOrder();
	Assert.assertTrue(orderpage.verifyOrderDisplay(productName));
	
}

@DataProvider
public Object[][] getToData() {
    return new Object[][] {
        {"sushmitha.r@gmail.com", "Sush@1994", "ADIDAS ORIGINAL"},
        {"sushmitha.ar@gmail.com", "Sush@1992", "IPHONE 13 PRO"}};
}
 


 
 
}