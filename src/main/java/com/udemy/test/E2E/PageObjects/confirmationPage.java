package com.udemy.test.E2E.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.udemy.test.E2E.AbstractComponents.AbstractComponent;

public class confirmationPage extends AbstractComponent {
	
	WebDriver driver;

	public confirmationPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);

	}
	
	// String expectedtext = wait.until(ExpectedConditions.visibilityOfElementLocated (By.cssSelector(".hero-primary"))).getText();
	
	By expectedText = (By.cssSelector(".hero-primary"));
	
	@FindBy(css=".hero-primary")
	WebElement confirmationMessage;

	 public  String verifyConfirmationMessage()
	 {
		 waitElementToBeAppear(expectedText);
		 return confirmationMessage.getText();

	 }

}
