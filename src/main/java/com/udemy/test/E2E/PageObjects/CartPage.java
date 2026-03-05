package com.udemy.test.E2E.PageObjects;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.udemy.test.E2E.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {

	WebDriver driver;

	//List <WebElement> cartlist = driver.findElements(By.cssSelector(".cart h3"));
	@FindBy(css=".cart h3")
	List<WebElement> productTitles ;

	//	WebElement checkout = driver.findElement(By.cssSelector(".totalRow button"));
	@FindBy(css=".totalRow button")
	WebElement checkout;

	public CartPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
	    super(driver);
		this.driver=driver;	
		PageFactory.initElements(driver, this);
	}

	//action method

	public Boolean cartlistVerify(String productname) {
		Boolean match = productTitles.stream().anyMatch(cartitem->cartitem.getText().equals(productname));
		return 	match;
	}

    public placeOrderPage goTocheckout()
    {
    	goToCart();
    	((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkout);
    	return new placeOrderPage(driver); //here we are defining the object befre itself..object creation
    	
    	
    }
    	
}



