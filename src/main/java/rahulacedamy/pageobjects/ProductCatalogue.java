package rahulacedamy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulacedamy.AbstractComponents.AbstractComponet;

public class ProductCatalogue extends AbstractComponet{

	
	WebDriver driver;
	
	
	//constructor
	
	public ProductCatalogue(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//Pagefactory
	
	@FindBy(xpath="//div[contains(@class, 'mb-3')]")
	List<WebElement> Products;
	
	@FindBy(css=".ng-tns-c11-3")
	WebElement spinner;
	
	By productsby=By.xpath("//div[contains(@class, 'mb-3')]");
	By addToCart= By.xpath(".//button[contains(text(),'Add To Cart')]");
	By toastermessage= By.cssSelector("#toast-container");
	
//	List<WebElement> products= driver.findElements(By.xpath("//div[contains(@class, 'mb-3')]"));
	public  List<WebElement> getproductlist()
	{
		waitforElementToappear(productsby);
		return Products;
		
		
	}
	
	public WebElement getProductName(String productName)
	{
		WebElement prod = Products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	public void addProducttoCart(String productName)
	{
		WebElement prod=getProductName(productName);
		prod.findElement(addToCart).click();
		waitforElementToappear(toastermessage);
		waitforElementToDisapper(spinner);
		
	}
	
	
}

