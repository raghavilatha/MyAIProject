package com.task3.question2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest {
	  private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	

	@BeforeMethod(alwaysRun = true)
	public void setUp() throws InterruptedException {
		System.setProperty("webdriver.gecko.driver",
				"C://Users//RaghaviAvuduri//MySoftwares//geckodriver//geckodriver.exe");
		WebDriver webDriver  = new FirefoxDriver();
		driver.set(webDriver);
		webDriver.manage().window().maximize();
		webDriver.get("https://the-internet.herokuapp.com/login");
		System.out.println("Before Method" + Thread.currentThread().getId()+webDriver);
	}

	@DataProvider(name = "loginData", parallel = true)
	public Object[][] loginData() {
		return new Object[][] {
				// username, password, expectedMessage, isSuccess
				{ "tomsmith", "SuperSecretPassword!", "You logged into a secure area!", true }, // valid
				{ "invalidUser", "invalidPass", "Your username is invalid!", false } // invalid
		};
	}

	@Test(dataProvider = "loginData")
	public void testLogin(String username, String password, String expectedMessage, boolean isSuccess) {
		System.out.println(
				username + Thread.currentThread().getId() + "**********" + password + Thread.currentThread().getId()+driver);
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		 WebDriver webDriver = driver.get();
		System.out.println("after method " + Thread.currentThread().getId()+webDriver);
		System.out.println(webDriver);
		if (webDriver != null) {
			try {
				webDriver.quit();
			} catch (Exception e) {
				System.out.println("Error during driver.quit(): " + e.getMessage());
			}
			driver.remove();
		}
	}}