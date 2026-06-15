
package com.task2.question3;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebtableTest {

    WebDriver driver;
    String url = "https://demoqa.com/menu#";

    @BeforeMethod
    public void setUp() {
        /*
         * System.setProperty("webdriver.gecko.driver",
         * "C://Users//RaghaviAvuduri//MySoftwares//geckodriver//geckodriver.exe");
         * driver = new FirefoxDriver(); driver.manage().window().maximize();
         * driver.get(url);
         */
       // WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    public void readSubSubItem1() throws InterruptedException {
        System.out.println("Test1 Thread: " + Thread.currentThread().getName());

        driver.get("https://the-internet.herokuapp.com/tables");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Thread.sleep(2000);

        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table1']//tbody/tr"));
        System.out.println("Rows count: " + rows.size());

        // Print original table rows
        System.out.println("Original table:");
        printTableRows(rows);

        // Sort by column index (0-based). Example: sort by last name column (index 0) ascending
        sortTableByColumn("//table[@id='table1']//tbody/tr", 0, true);

        // Example: sort by email column (index 2) descending
        sortTableByColumn("//table[@id='table1']//tbody/tr", 2, false);
    }

    /**
     * Reads the rows from the given xpath, sorts them by the text in column colIndex
     * (0-based), and prints the sorted rows.
     */
    private void sortTableByColumn(String rowsXpath, int colIndex, boolean ascending) {
        List<WebElement> rows = driver.findElements(By.xpath(rowsXpath));

        // Convert table rows to a list of cell text lists
        List<List<String>> tableData = new ArrayList<>();
        for (WebElement row : rows) {
            List<String> cells = row.findElements(By.tagName("td")).stream()
                    .map(WebElement::getText)
                    .collect(Collectors.toList());
            tableData.add(cells);
        }

        // Validate column index
        if (tableData.isEmpty() || colIndex < 0 || colIndex >= tableData.get(0).size()) {
            System.out.println("Invalid column index: " + colIndex);
            return;
        }

        // Sort by the specified column (case-insensitive)
        Comparator<List<String>> comparator = Comparator.comparing(
                r -> r.get(colIndex).toLowerCase()
        );
        if (!ascending) {
            comparator = comparator.reversed();
        }
        tableData.sort(comparator);

        // Print sorted table
        System.out.println("Sorted by column " + colIndex + " (" + (ascending ? "asc" : "desc") + "):");
        for (List<String> row : tableData) {
            System.out.println(String.join(" | ", row));
        }
    }

    private void printTableRows(List<WebElement> rows) {
        for (WebElement row : rows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));
            List<String> texts = cols.stream().map(WebElement::getText).collect(Collectors.toList());
            System.out.println(String.join(" | ", texts));
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
