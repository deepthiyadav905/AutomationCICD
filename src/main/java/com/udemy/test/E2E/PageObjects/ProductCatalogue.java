package com.udemy.test.E2E.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.udemy.test.E2E.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

	WebDriver driver;

	// constructor to pass the driver from test method to here
	public ProductCatalogue(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// pagefactory
	// List<WebElement> productslist =
	// driver.findElements(By.cssSelector(".col-lg-4"));
	@FindBy(css = ".col-lg-4")
	List<WebElement> products;

	@FindBy(css = ".ng-animated")
	WebElement spinner;

	// Bylocator
	By addtocart = By.cssSelector(".card-body button:last-of-type");
	By toastmessage = By.cssSelector("#toast-container");

	// method to return the products list
	public List<WebElement> productlist() {
		return products;
	}

	// To find the product by name
	public WebElement getProductByName(String productname) {
		WebElement Prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst()
				.orElse(null);
		return Prod;
	}

	// add the item to cart
	public void addToCart(String productname) {
		WebElement Prod = getProductByName(productname);
		Prod.findElement(addtocart).click();
		waitElementToBeAppear(toastmessage);
		waitElementToBedisAppear(spinner);

	}

	public CartPage goToCartPage() {
		goToCart();
		return new CartPage(driver);
	}

}
