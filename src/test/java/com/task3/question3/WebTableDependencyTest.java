package com.task3.question3;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

public class WebTableDependencyTest {
	WebDriver driver;
    String firstName = "John";
    String lastName = "Doe";
    String email = "john.doe@example.com";
    String age = "30";
    String salary = "50000";
    String department = "IT";

    @BeforeClass
    public void setUp() {
    	System.setProperty("webdriver.gecko.driver",
				"C://Users//RaghaviAvuduri//MySoftwares//geckodriver//geckodriver.exe");
    	driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    @Test
    public void testNavigateAndVerifyTitle() throws InterruptedException {
        driver.get("https://demoqa.com/webtables");
    	Thread.sleep(10000);
        String expectedTitle = "DEMOQA";
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains(expectedTitle), "Page title does not match!");
    }

    @Test(dependsOnMethods = {"testNavigateAndVerifyTitle"})
    public void testAddItemInWebTable() {
        driver.findElement(By.id("addNewRecordButton")).click();

        driver.findElement(By.id("firstName")).sendKeys(firstName);
        driver.findElement(By.id("lastName")).sendKeys(lastName);
        driver.findElement(By.id("userEmail")).sendKeys(email);
        driver.findElement(By.id("age")).sendKeys(age);
        driver.findElement(By.id("salary")).sendKeys(salary);
        driver.findElement(By.id("department")).sendKeys(department);

        driver.findElement(By.id("submit")).click();

        // Optionally, verify the modal is closed
        Assert.assertTrue(driver.findElements(By.id("registration-form-modal")).isEmpty() ||
                !driver.findElement(By.id("registration-form-modal")).isDisplayed(),
                "Registration modal did not close after submit.");
    }

    @Test(dependsOnMethods = {"testAddItemInWebTable"})
    public void testVerifyTableDataContainsLatestItem() {
        // Find the table and check for the newly added item
        WebElement table = driver.findElement(By.className("rt-table"));
        String tableText = table.getText();

        Assert.assertTrue(tableText.contains(firstName), "First name not found in table!");
        Assert.assertTrue(tableText.contains(lastName), "Last name not found in table!");
        Assert.assertTrue(tableText.contains(email), "Email not found in table!");
        Assert.assertTrue(tableText.contains(age), "Age not found in table!");
        Assert.assertTrue(tableText.contains(salary), "Salary not found in table!");
        Assert.assertTrue(tableText.contains(department), "Department not found in table!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }

}
