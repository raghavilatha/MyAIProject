package com.webtable;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebtableTest {
	
	WebDriver driver;
	String url="https://demoqa.com/menu#";

    @BeforeMethod
    public void setUp() {
		/*
		 * System.setProperty("webdriver.gecko.driver",
		 * "C://Users//RaghaviAvuduri//MySoftwares//geckodriver//geckodriver.exe");
		 * driver = new FirefoxDriver(); driver.manage().window().maximize();
		 * driver.get(url);
		 */
    	
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
    }

    @Test
    public void readSubSubItem1() throws InterruptedException {
        System.out.println("Test1 Thread ID: " + Thread.currentThread().getId());
        
        driver.get("https://the-internet.herokuapp.com/tables");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(5000);
		
		
		List<WebElement> rows=driver.findElements(By.xpath("//table[@id='table1']//tbody/tr"));
		System.out.println("Rows count: " + rows.size());
		
		/*
		 * WebElement table = driver.findElement(By.tagName("table"));
		 * System.out.println(table.getText());
		 */
		
		for (WebElement row : rows) {

			// System.out.println(row.getText());

			List<WebElement> cols = row.findElements(By.tagName("td"));
			for (WebElement col : cols) {

				System.out.print(col.getText() + " ");
				
				if (col.getText().trim().equalsIgnoreCase("Conway")) {
					
					String link = row.findElement(By.tagName("a")).getText();
					System.out.println("edit link text: " + link);

				}

				// table[@id='table1']//tbody/tr/td[text()='Doe']/following-sibling::td/a[text()='edit']

			}

		}}
		
		@Test
	    public void testWebTable() throws InterruptedException{
	        System.out.println("Test1 Thread ID: " + Thread.currentThread().getId());
	        
	        driver.get("https://demoqa.com/webtables");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			//Thread.sleep(5000);
			
			
		
			
			
			
			WebDriverWait wait =
	                new WebDriverWait(driver, Duration.ofSeconds(10));

	        String expectedName = "Kierra";

	        boolean found = false;

	        while(true) {
	        	
	        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//table//tbody/tr")));
		
	        	List<WebElement> rows=driver.findElements(By.xpath("//table//tbody/tr"));
				System.out.println("Rows count: " + rows.size());
				
				
			for (WebElement row : rows) {

				// System.out.println(row.getText());

				List<WebElement> cols = row.findElements(By.tagName("td"));
				for (WebElement col : cols) {

					System.out.print(col.getText() + " ");
					
					if (col.getText().trim().equalsIgnoreCase(expectedName)) {
						
						WebElement link = row.findElement(By.xpath("//table/tbody/tr/td/div/span[@title='Edit']/*[name()='svg']"));
						link.click();
						System.out.println("edit link text: " + link);
						 found = true;
						break;

					}

					// table[@id='table1']//tbody/tr/td[text()='Doe']/following-sibling::td/a[text()='edit']

				}

			}
			
			 if(found) {
	                break;
	            }
			 
			 WebElement nextButton=driver.findElement(By.xpath("//button[text()='Next']"));
			 if(!nextButton.isEnabled()) {
				 System.out.println("Employee not found");
			 }
			 
			 nextButton.click();
			
			 
			 
	        }
	        
	        
	        


		/*
		 * Actions actions = new Actions(driver); WebElement mainItem2 =
		 * driver.findElement(By.xpath("//a[text()='Main Item 2']"));
		 * actions.moveToElement(mainItem2).perform(); Thread.sleep(500); // Wait for
		 * submenu
		 * 
		 * WebElement subSubList =
		 * driver.findElement(By.xpath("//a[text()='SUB SUB LIST »']"));
		 * actions.moveToElement(subSubList).perform(); Thread.sleep(500); // Wait for
		 * sub-submenu
		 * 
		 * WebElement subSubItem1 =
		 * driver.findElement(By.xpath("//a[text()='Sub Sub Item 1']")); String text =
		 * subSubItem1.getText(); System.out.println("Sub Sub Item 1 Text: " + text);
		 * 
		 * Assert.assertEquals(text, "Sub Sub Item 1");
		 */
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
