package com.udemy.test.SeleniumE2E.Tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.udemy.test.E2E.PageObjects.LoginPage;

public class Standalone {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String productname="ZARA COAT 3";
		WebDriver driver =new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		LoginPage lp=new LoginPage(driver);
//		driver.findElement(By.xpath("//input[@formcontrolname='userEmail']")).sendKeys("automation2026@gmail.com");
//		driver.findElement(By.xpath("//input[@formcontrolname='userPassword']")).sendKeys("Register@123");
//		driver.findElement(By.cssSelector("input#login")).click();
		List<WebElement> productslist = driver.findElements(By.cssSelector(".col-lg-4"));
		WebElement Prod = productslist.stream().filter(product->product.
				findElement(By.cssSelector("b")).getText().equals(productname)).findFirst().orElse(null);
		Prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.cssSelector("#toast-container")));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animated")));
		wait.until(ExpectedConditions.elementToBeClickable(
				By.cssSelector("[routerlink*='cart']"))).click();
		List <WebElement> cartlist = driver.findElements(By.cssSelector(".cart h3"));
		Boolean match = cartlist.stream().anyMatch(cartitem->cartitem.getText().equals(productname));
		Assert.assertTrue(match);
		WebElement checkout = driver.findElement(By.cssSelector(".totalRow button"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkout);
		WebElement country = driver.findElement(By.cssSelector("[placeholder='Select Country']"));
		country.sendKeys("India");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		WebElement indiafind= driver.findElement(By.cssSelector(".ta-item:nth-child(3)"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", indiafind);
		WebElement placeOrder = driver.findElement(By.cssSelector(".action__submit"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", placeOrder);
		 String expectedtext = wait.until(ExpectedConditions.visibilityOfElementLocated
				 (By.cssSelector(".hero-primary"))).getText();
		 System.out.println(expectedtext);
		 Assert.assertEquals(expectedtext, "THANKYOU FOR THE ORDER.");
		 }
}
