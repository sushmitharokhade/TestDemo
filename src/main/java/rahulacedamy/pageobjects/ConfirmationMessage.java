package rahulacedamy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulacedamy.AbstractComponents.AbstractComponet;

public class ConfirmationMessage extends AbstractComponet {
	WebDriver driver;

	public ConfirmationMessage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//h1[@class='hero-primary']")
	WebElement confirmmsg;

	public String confirmationMessage() {
		waitforElementToappear(By.xpath("//h1[@class='hero-primary']"));
		return confirmmsg.getText();

	}

}
