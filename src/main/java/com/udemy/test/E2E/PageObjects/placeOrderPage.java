package com.udemy.test.E2E.PageObjects;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.udemy.test.E2E.AbstractComponents.AbstractComponent;

public class placeOrderPage extends AbstractComponent {

	WebDriver driver;
	public placeOrderPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver=driver;	
		PageFactory.initElements(driver, this);
	}
	
	//WebElement country = driver.findElement(By.cssSelector("[placeholder='Select Country']"));
	@FindBy(css="[placeholder='Select Country']")
	WebElement country;
	
	//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

	By countrylist= By.cssSelector(".ta-results");
	
	
	//WebElement indiafind= driver.findElement(By.cssSelector(".ta-item:nth-child(3)"));
	@FindBy(css=".ta-item:nth-child(3)")
	WebElement indiafind;
	
	
	//WebElement placeOrder = driver.findElement(By.cssSelector(".action__submit"));
	@FindBy(css=".action__submit")
	WebElement placeOrder;
	
	
	public confirmationPage countryselection(String countryname)
	{
		country.sendKeys(countryname);
		waitElementToBeAppear(countrylist);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", indiafind);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", placeOrder);
		return new confirmationPage(driver);
		
	}

}
