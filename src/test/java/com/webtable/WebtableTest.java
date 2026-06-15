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
		
		for (WebElement row : rows) {
			List<WebElement> cols = row.findElements(By.tagName("td"));
			for (WebElement col : cols) {

				System.out.print(col.getText() + " ");
				
				if (col.getText().trim().equalsIgnoreCase("Conway")) {
					
					String link = row.findElement(By.tagName("a")).getText();
					System.out.println("edit link text: " + link);

				}
			}
		}
    }

	@Test
	public void testWebTable() throws InterruptedException {
        System.out.println("Test1 Thread ID: " + Thread.currentThread().getId());
        
        driver.get("https://demoqa.com/webtables");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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
    }

	@Test
	public void testFilterTable() throws InterruptedException {
        System.out.println("Filter Table Test Thread ID: " + Thread.currentThread().getId());
        
        driver.get("https://demoqa.com/webtables");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Type to search']"));
        searchBox.clear();
        searchBox.sendKeys("Kierra");
        Thread.sleep(1000);
        
        List<WebElement> filteredRows = driver.findElements(By.xpath("//div[@role='row']"));
        System.out.println("Rows after filtering: " + filteredRows.size());
        
        boolean found = false;
        for (WebElement row : filteredRows) {
            String rowText = row.getText();
            if (rowText.contains("Kierra")) {
                System.out.println("Found Kierra in row: " + rowText);
                found = true;
                break;
            }
        }
        
        if (found) {
            System.out.println("Filter test passed - Kierra found in filtered results");
        } else {
            System.out.println("Filter test failed - Kierra not found");
        }
        
        searchBox.clear();
        Thread.sleep(1000);
    }

	@Test
	public void testColumnSorting() throws InterruptedException {
        System.out.println("Column Sorting Test Thread ID: " + Thread.currentThread().getId());
        
        driver.get("https://demoqa.com/webtables");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        WebElement firstNameHeader = driver.findElement(By.xpath("//span[text()='First Name']"));
        firstNameHeader.click();
        Thread.sleep(1000);
        
        List<WebElement> firstNameCells = driver.findElements(By.xpath("//div[@role='gridcell'][1]"));
        System.out.println("First names after sorting:");
        for (int i = 0; i < Math.min(3, firstNameCells.size()); i++) {
            System.out.println(firstNameCells.get(i).getText());
        }
        
        firstNameHeader.click();
        Thread.sleep(1000);
        System.out.println("First names after reverse sorting:");
        
        List<WebElement> reversedNameCells = driver.findElements(By.xpath("//div[@role='gridcell'][1]"));
        for (int i = 0; i < Math.min(3, reversedNameCells.size()); i++) {
            System.out.println(reversedNameCells.get(i).getText());
        }
    }

	@Test
	public void testDeleteRecord() throws InterruptedException {
        System.out.println("Delete Record Test Thread ID: " + Thread.currentThread().getId());
        
        driver.get("https://demoqa.com/webtables");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        List<WebElement> initialRows = driver.findElements(By.xpath("//div[@role='row']"));
        int initialRowCount = initialRows.size();
        System.out.println("Initial row count: " + initialRowCount);
        
        WebElement deleteButton = driver.findElement(By.xpath("(//span[@title='Delete'])[1]"));
        deleteButton.click();
        Thread.sleep(1000);
        
        List<WebElement> updatedRows = driver.findElements(By.xpath("//div[@role='row']"));
        int updatedRowCount = updatedRows.size();
        System.out.println("Updated row count after deletion: " + updatedRowCount);
        
        if (updatedRowCount < initialRowCount) {
            System.out.println("Delete test passed - Record deleted successfully");
        } else {
            System.out.println("Delete test failed - Row count did not decrease");
        }
    }

	@Test
	public void testPaginationNavigation() throws InterruptedException {
        System.out.println("Pagination Navigation Test Thread ID: " + Thread.currentThread().getId());
        
        driver.get("https://demoqa.com/webtables");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        List<WebElement> initialRows = driver.findElements(By.xpath("//div[@role='row']"));
        System.out.println("Initial rows on page 1: " + initialRows.size());
        
        WebElement nextButton = driver.findElement(By.xpath("//button[text()='Next']"));
        if (nextButton.isEnabled()) {
            nextButton.click();
            Thread.sleep(1000);
            
            List<WebElement> page2Rows = driver.findElements(By.xpath("//div[@role='row']"));
            System.out.println("Rows on page 2: " + page2Rows.size());
            
            WebElement previousButton = driver.findElement(By.xpath("//button[text()='Previous']"));
            previousButton.click();
            Thread.sleep(1000);
            
            List<WebElement> backToPage1Rows = driver.findElements(By.xpath("//div[@role='row']"));
            System.out.println("Rows after returning to page 1: " + backToPage1Rows.size());
            System.out.println("Pagination test completed successfully");
        } else {
            System.out.println("Next button not enabled - Cannot test pagination");
        }
    }


	

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
