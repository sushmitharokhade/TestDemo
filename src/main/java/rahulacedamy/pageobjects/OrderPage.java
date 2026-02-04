package rahulacedamy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulacedamy.AbstractComponents.AbstractComponet;

public class OrderPage extends AbstractComponet{

	
	WebDriver driver;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//tr/td[2]")
	private List<WebElement> orderList;


	public boolean verifyOrderDisplay(String productName) throws InterruptedException {
		waitForListToAppear(orderList);
//		for(WebElement order:orderList)
//		{
//			System.out.println(order.getText());
//		}
		boolean match=orderList.stream().anyMatch(product -> product.getText().equalsIgnoreCase(productName));
			return match;	
		
	}

}
