package com.udemy.test.E2E.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.udemy.test.E2E.AbstractComponents.AbstractComponent;

public class LoginPage extends AbstractComponent {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// WebElement
	// email=driver.findElement(By.xpath("//input[@formcontrolname='userEmail']"));
	// email.sendKeys("automation2026@gmail.com");

	// pagefactory
	// driver.findElement(By.xpath("//input[@formcontrolname='userEmail']")).sendKeys("automation2026@gmail.com");
	// driver.findElement(By.xpath("//input[@formcontrolname='userPassword']")).sendKeys("Register@123");
	// driver.findElement(By.cssSelector("input#login")).click();
	//
	@FindBy(xpath = "//input[@formcontrolname='userEmail']")
	WebElement useremail;

	// run time findby will construct like
	// this..driver.findElement(By.xpath("//input[@formcontrolname='userEmail']"))
	// but here where is driver..so the construction of this will be triggered when
	// we call PageFactory.initElements,
	// it will use the driver, which was in arguments
	@FindBy(xpath = "//input[@formcontrolname='userPassword']")
	WebElement userpassword;

	@FindBy(css = "input#login")
	WebElement submit;

	@FindBy(id = "toast-container")
	WebElement toastContainer;

	@FindBy(css = ".toast-message")
	WebElement errorMessage;

	// action method

	public ProductCatalogue login(String email, String password) {
		useremail.sendKeys(email);
		userpassword.sendKeys(password);
		waitwebElementToBeAppear(submit);
		submit.click();
		return new ProductCatalogue(driver);
	}

	public String getErrorMessage() {

		waitwebElementToBeAppear(errorMessage);
		return errorMessage.getText();

	}

	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");

	}

}
