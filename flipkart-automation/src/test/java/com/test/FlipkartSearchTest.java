package com.test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;

public class FlipkartSearchTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
    }

    @Test
    public void searchProductTest() {

        // 1. Launch Flipkart
        driver.get("https://www.flipkart.com");

        // Close login popup
        try {
            WebElement closeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='✕']")));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("Popup not shown");
        }

        // 2. Enter search keyword
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("q")));
        searchBox.sendKeys("mobile phone");

        // 3. Submit search
        searchBox.sendKeys(Keys.ENTER);

        // 4. Verify results
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div._1YokD2")));

        List<WebElement> products =
                driver.findElements(By.cssSelector("div._4rR01T"));

        System.out.println("Total Products Found: " + products.size());

        if (products.size() > 0) {
            System.out.println("Search results displayed successfully");
        } else {
            throw new RuntimeException("No search results found");
        }

        // 5. Click first product
        products.get(0).click();

        // Switch to new tab
        for (String tab : driver.getWindowHandles()) {
            driver.switchTo().window(tab);
        }

        // Verify product page
        WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.B_NuCI")));

        System.out.println("Product Title: " + title.getText());
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}
