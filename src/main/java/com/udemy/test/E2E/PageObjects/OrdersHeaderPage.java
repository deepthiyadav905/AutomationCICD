package com.udemy.test.E2E.PageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.udemy.test.E2E.AbstractComponents.AbstractComponent;

public class OrdersHeaderPage extends AbstractComponent {

	WebDriver driver;

	@FindBy(css = "tr td:nth-child(3)")
	List<WebElement> ordersList;

	public OrdersHeaderPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// action method

	public Boolean verifyOrderDisplay(String productname) {
		goToHeaders();

		Boolean match = ordersList.stream().anyMatch(OrderItem -> OrderItem.getText().equals(productname));
		return match;
	}

}
