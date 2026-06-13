package com.task2.question1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GoogleTest {

	WebDriver driver;
	String url = "https://google.com";

	@BeforeMethod
	public void setUp() {
		System.setProperty("webdriver.gecko.driver",
				"C://Users//RaghaviAvuduri//MySoftwares//geckodriver//geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get(url);
		System.out.println("Browser opened and navigated to Google.");
	}

	@Test
	public void verifyGoogleTitle() {
		String expectedTitle = "Google";
		String actualTitle = driver.getTitle();
		System.out.println("Verifying page title...");
		Assert.assertEquals(actualTitle, expectedTitle, "Page title is not as expected!");
	}

	@Test
	public void verifyPageLoad() {
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("google.com"), "Page did not load successfully!");
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
			System.out.println("Browser closed.");
		}
	}

}
