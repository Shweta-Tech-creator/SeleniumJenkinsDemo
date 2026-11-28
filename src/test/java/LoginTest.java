import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTest {

    WebDriver driver;
    WebDriverWait wait;

    // Setup browser before test
    @BeforeEach
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--headless=new");
        options.addArguments("--window-size=1366,768");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        // ChromeDriver installed manually
        System.setProperty(
                "webdriver.chrome.driver",
                "/usr/local/bin/chromedriver"
        );

        driver = new ChromeDriver(options);

        // Wait up to 15 seconds for elements
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Login automation test
    @Test
    public void testLogin() {

        // Open website
        driver.get("https://www.saucedemo.com/");

        // Wait for username field
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("user-name")
        ));

        // Enter username
        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        // Enter password
        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        // Click login button
        driver.findElement(By.id("login-button"))
                .click();

        // Wait until inventory page opens
        wait.until(ExpectedConditions.urlContains("inventory"));

        // Wait for Products title to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("title")
        ));

        // Get title
        String actualTitle = driver.findElement(By.className("title"))
                .getText();

        // Verify login successful
        assertEquals("Products", actualTitle);

        System.out.println("================================");
        System.out.println("LOGIN TEST PASSED!");
        System.out.println("Actual Title: " + actualTitle);
        System.out.println("URL: " + driver.getCurrentUrl());
        System.out.println("================================");
    }

    // Close browser after test
    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}