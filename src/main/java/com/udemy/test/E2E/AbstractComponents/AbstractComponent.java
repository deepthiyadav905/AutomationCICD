package com.udemy.test.E2E.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.udemy.test.E2E.PageObjects.OrdersHeaderPage;

public class AbstractComponent {
//always try to write the headers page items code in abstract component..
	WebDriver driver;

	public AbstractComponent(WebDriver driver) {
		// TODO Auto-generated constructor stub

		this.driver = driver;
	}

	By cartHeader = By.cssSelector("[routerlink*='cart']");

	@FindBy(css = "[routerlink*='myorders']")
	WebElement orders;

	public void waitElementToBeAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}

	public void waitwebElementToBeAppear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}

	public void waitElementToBedisAppear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}

	public void goToCart() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(cartHeader)).click();
	}

	public OrdersHeaderPage goToHeaders() {
		orders.click();
		OrdersHeaderPage op = new OrdersHeaderPage(driver);
		return op;
	}

}
