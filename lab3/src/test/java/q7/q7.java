package q7;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class q7 {

    WebDriver driver;
    String baseUrl = "https://www.linkedin.com/login";

    @BeforeTest
    public void setup() {
        // ChromeDriver must be in PATH or set explicitly
        // Example: System.setProperty("webdriver.chrome.driver", "/usr/local/bin/chromedriver");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(baseUrl);
        System.out.println("LinkedIn login page opened.");
    }

    @Test
    public void loginAndVerify() throws InterruptedException {

        // Securely fetch credentials from environment variables
        String username = System.getenv("LINKEDIN_USERNAME");
        String password = System.getenv("LINKEDIN_PASSWORD");

        if (username == null || password == null) {
            throw new IllegalStateException(
                "Environment variables LINKEDIN_USERNAME and LINKEDIN_PASSWORD must be set."
            );
        }

        // Locate login fields
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));

        // Enter credentials
        usernameField.sendKeys(username);
        System.out.println("Entered username.");

        passwordField.sendKeys(password);
        System.out.println("Entered password.");

        loginButton.click();
        System.out.println("Clicked login button.");

        // Wait for redirect to feed page
        Thread.sleep(8000);  // Adjust if network is slow

        // Verify URL after login
        String expectedUrl = "https://www.linkedin.com/feed/";
        String actualUrl = driver.getCurrentUrl();

        System.out.println("Current URL after login: " + actualUrl);

        if (actualUrl.startsWith(expectedUrl)) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Login Failed!");
        }

        // TestNG assertion
        Assert.assertTrue(actualUrl.startsWith(expectedUrl),
                "Login failed: URL does not match expected feed URL.");
    }

    @AfterTest
    public void teardown() {
        driver.quit();
        System.out.println("Browser closed.");
    }
}
