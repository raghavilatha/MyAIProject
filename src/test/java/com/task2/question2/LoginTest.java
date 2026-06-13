package com.task2.question2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
	WebDriver driver;
	String url = " https://the-internet.herokuapp.com/login";

	@BeforeMethod
	public void setUp() {
		System.setProperty("webdriver.gecko.driver",
				"C://Users//RaghaviAvuduri//MySoftwares//geckodriver//geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get(url);
		System.out.println("Browser opened and navigated to herokuapp.");
	}

	@Test
	public void testLoginSuccess() {
		// Enter username
		driver.findElement(By.id("username")).sendKeys("tomsmith");
		// Enter password
		driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
		// Click Login
		driver.findElement(By.cssSelector("button[type='submit']")).click();

		// Assert successful login
		WebElement successMessage = driver.findElement(By.cssSelector(".flash.success"));
		Assert.assertTrue(successMessage.isDisplayed(), "Success message not displayed!");
		Assert.assertTrue(successMessage.getText().contains("You logged into a secure area!"), "Login failed!");
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
