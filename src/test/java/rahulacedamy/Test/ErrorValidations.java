package rahulacedamy.Test;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulacedamy.TestComponents.BaseTest;
import rahulacedamy.pageobjects.CartPage;
import rahulacedamy.pageobjects.CheckoutPage;
import rahulacedamy.pageobjects.ConfirmationMessage;
import rahulacedamy.pageobjects.Landingpage;
import rahulacedamy.pageobjects.ProductCatalogue;

public class ErrorValidations extends BaseTest{

@Test(groups="ErrorHandling")
public void errormessage() throws IOException, InterruptedException
{
		String productname = "ZARA COAT 33";
		

		landingpage.Loginapplication("sushmith.r@gmail.com", "Sush@1994");
		Assert.assertEquals("Incorrect email or password.",landingpage.errormessage());
}	
		
		@Test
		public void ProductErrorValidation() throws InterruptedException
		{
			String productname = "ZARA COAT 3";
			ProductCatalogue productscatalogue=landingpage.Loginapplication("sushmitha.r@gmail.com", "Sush@1994");
			
			List<WebElement> products = productscatalogue.getproductlist();
			productscatalogue.addProducttoCart(productname);
			
			CartPage CartPage =productscatalogue.goTOCart();
			boolean match = CartPage.verifyProductfromCart("ZARA COAT 33");
			Assert.assertFalse(match);
		}

		

		
	}
