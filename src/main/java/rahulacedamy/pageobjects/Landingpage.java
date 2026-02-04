package rahulacedamy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulacedamy.AbstractComponents.AbstractComponet;

public class Landingpage extends AbstractComponet {

	WebDriver driver;

	// constructor

	public Landingpage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Pagefactory
	@FindBy(id = "userEmail")
	WebElement username;

//	driver.findElement(By.id("userPassword"))

	@FindBy(id = "userPassword")
	WebElement passwordele;

	@FindBy(id = "login")
	WebElement login;

	
	@FindBy(xpath = "//div[contains(@class,'toast-error')]")
	WebElement errormessage;
	
	
	//div[contains(class,'toast-message')]
	public ProductCatalogue Loginapplication(String email, String password) {
		username.sendKeys(email);
		passwordele.sendKeys(password);
		login.click();
		ProductCatalogue productscatalogue = new ProductCatalogue(driver);
		return productscatalogue;

	}
	
	public String errormessage()
	{
		waitforwebElementToappear(errormessage);
		return errormessage.getText();
		
	}

	public void Goto() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}

}
//	WebElement username= driver.findElement(By.id("userEmail"));
