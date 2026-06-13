package com.task4.question1;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(CustomTestListener.class)
public class BrokenLinksTest {
	WebDriver driver;

    @BeforeClass
    public void setUp() {
    	System.setProperty("webdriver.gecko.driver",
				"C://Users//RaghaviAvuduri//MySoftwares//geckodriver//geckodriver.exe");
    	driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/broken");
    }

    @Test
    public void validateAllLinksAreValid() {
        List<WebElement> links = driver.findElements(By.tagName("a"));
        for (WebElement link : links) {
            String url = link.getAttribute("href");
            if (url == null || url.isEmpty()) {
                System.out.println("URL is empty or null for link: " + link.getText());
                continue;
            }
            try {
                HttpURLConnection connection = (HttpURLConnection) (new URL(url).openConnection());
                connection.setRequestMethod("HEAD");
                connection.connect();
                int responseCode = connection.getResponseCode();
                System.out.println("Checking link: " + url + " | Response Code: " + responseCode);
                Assert.assertTrue(responseCode < 400, "Broken link found: " + url + " | Response Code: " + responseCode);
            } catch (Exception e) {
                Assert.fail("Exception for link: " + url + " | Exception: " + e.getMessage());
            }
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}