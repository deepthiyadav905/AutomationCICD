package com.udemy.test.SeleniumE2E.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.udemy.test.E2E.PageObjects.CartPage;
import com.udemy.test.E2E.PageObjects.OrdersHeaderPage;
import com.udemy.test.E2E.PageObjects.ProductCatalogue;
import com.udemy.test.E2E.PageObjects.confirmationPage;
import com.udemy.test.E2E.PageObjects.placeOrderPage;
import com.udemy.test.SeleniumE2E.TestComponents.Basetest;

public class Standalone2 extends Basetest {
	String productname = "ZARA COAT 3";
	String countryname = "India";

	@Test(dataProvider = "getData", groups = { "purchaseOrder" })

	public void submitOrderTest(HashMap<String, String> input) throws Exception {

		// loginPageclass info

		// Product catalogue info
		// ProductCatalogue pc = lp.login("automation2026@gmail.com", "Register@123");
		ProductCatalogue pc = lp.login(input.get("email"), input.get("password"));
		List<WebElement> products = pc.productlist();
		pc.addToCart(productname);

		// cart page
		CartPage cp = pc.goToCartPage();
		Boolean match = cp.cartlistVerify(input.get("productname"));
		Assert.assertTrue(match); // validations should be here only(in this file)

		// placeorderpage
		placeOrderPage pop = cp.goTocheckout();

		// confirmation page;
		confirmationPage cnp = pop.countryselection(input.get("countryname"));
		String confirmationMessage = cnp.verifyConfirmationMessage();
		Assert.assertEquals(confirmationMessage, "THANKYOU FOR THE ORDER.");
	}

	@Test(dependsOnMethods = { "submitOrderTest" })
	public void orderHistoryTest() {
		ProductCatalogue pc = lp.login("automaion2026@gmail.com", "Register@123");
		OrdersHeaderPage op = pc.goToHeaders();
		Assert.assertTrue(op.verifyOrderDisplay(productname));
	}

	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = getJsonDataToMap(
				"\\src\\test\\java\\com\\udemy\\test\\SeleniumE2E\\data\\purchaseOrder.json");

		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}
	/*
	 * //by using hasmap HashMap<String,String> map= new HashMap();
	 * map.put("email","automation2026@gmail.com");
	 * map.put("password","Register@123"); map.put("productname","ZARA COAT 3");
	 * map.put("countryname","India");
	 * 
	 * 
	 * HashMap<String,String> map1= new HashMap();
	 * map1.put("email","automation2026@gmail.com");
	 * map1.put("password","Register@123"); map1.put("productname","ZARA COAT 3");
	 * map1.put("countryname","Ind");
	 * 
	 * return new Object[][] { { map},{map1}};
	 */

	/*
	 * //by using array
	 * 
	 * @DataProvider public Object[][] getData() { return new Object[][] { {
	 * "automation2026@gmail.com", "Register@123", "ZARA COAT 3", "India" }, {
	 * "automation2029@gmail.com", "Register@123", "ADIDAS ORIGINAL", "India" } };
	 * 
	 * }
	 */

	// screenshot for failed testcasey

}
