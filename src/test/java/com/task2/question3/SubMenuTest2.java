package com.task2.question3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SubMenuTest2 {
	WebDriver driver;
	String url="https://demoqa.com/menu#";

	@BeforeMethod
	public void setUp() {
		System.setProperty("webdriver.gecko.driver",
				"C://Users//RaghaviAvuduri//MySoftwares//geckodriver//geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}

	@Test
	public void readSubSubItem2() throws InterruptedException {
		System.out.println("Test2 Thread ID: " + Thread.currentThread().getId());

		Actions actions = new Actions(driver);
		WebElement mainItem2 = driver.findElement(By.xpath("//a[text()='Main Item 2']"));
		actions.moveToElement(mainItem2).perform();
		Thread.sleep(500); // Wait for submenu

		WebElement subSubList = driver.findElement(By.xpath("//a[text()='SUB SUB LIST »']"));
		actions.moveToElement(subSubList).perform();
		Thread.sleep(500); // Wait for sub-submenu

		WebElement subSubItem2 = driver.findElement(By.xpath("//a[text()='Sub Sub Item 2']"));
		String text = subSubItem2.getText();
		System.out.println("Sub Sub Item 2 Text: " + text);

		Assert.assertEquals(text, "Sub Sub Item 2");
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}
}

