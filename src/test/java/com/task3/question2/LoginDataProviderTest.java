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

public class LoginDataProviderTest {
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	@BeforeMethod
	public void setUp() throws InterruptedException {
		// System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");
		// System.setProperty("webdriver.chrome.driver","C://Users//RaghaviAvuduri//MySoftwares//chromedriver//chromedriver.exe");
		System.setProperty("webdriver.gecko.driver",
				"C://Users//RaghaviAvuduri//MySoftwares//geckodriver//geckodriver.exe");
		WebDriver webDriver = new FirefoxDriver();
		driver.set(webDriver);
		webDriver.manage().window().maximize();
		Thread.sleep(1000);
		webDriver.get("https://the-internet.herokuapp.com/login");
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
	public void testLogin(String username, String password, String expectedMessage, boolean isSuccess)
			throws InterruptedException {
		WebDriver webDriver = driver.get();
		webDriver.findElement(By.id("username")).sendKeys(username);
		webDriver.findElement(By.id("password")).sendKeys(password);
		webDriver.findElement(By.cssSelector("button[type='submit']")).click();

		WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(5));
		WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
		String actualText = message.getText();

		System.out.println("Thread ID: " + Thread.currentThread().getId() + " | Username: " + username + " | Result: "
				+ actualText);

		Assert.assertTrue(actualText.contains(expectedMessage), "Expected message not found for username: " + username);

		if (isSuccess) {
			Assert.assertTrue(actualText.contains("You logged into a secure area!"), "Login should succeed.");
			// webDriver.findElement(By.xpath("//h4/following-sibling::a/i[normalize-space(text())='Logout']")).click();
			Thread.sleep(5000);
		} else {
			Assert.assertTrue(actualText.contains("invalid"), "Login should fail.");
		}

	}

	@AfterMethod
	public void tearDown() {
		WebDriver webDriver = driver.get();
		System.out.println("after method " + Thread.currentThread().getId() + webDriver);
		System.out.println(webDriver);
		if (webDriver != null) {
			try {
				webDriver.quit();
			} catch (Exception e) {
				System.out.println("Error during driver.quit(): " + e.getMessage());
			}
			driver.remove();
		}
	}
}