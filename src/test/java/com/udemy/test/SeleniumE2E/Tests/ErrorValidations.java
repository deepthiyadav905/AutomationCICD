package com.udemy.test.SeleniumE2E.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.udemy.test.SeleniumE2E.TestComponents.Basetest;
import com.udemy.test.SeleniumE2E.TestComponents.Retry;

public class ErrorValidations extends Basetest {

	@Test(groups = { "Error handling" }, retryAnalyzer = Retry.class)

	public void submitOrderTest() throws Exception {
		String productname = "ZARA COAT 3";
		String countryname = "India";
		lp.login("automation2026@gmail.com", "Register@123");
		Assert.assertEquals(lp.getErrorMessage(), "Incorrect email or password.");
	}
}
