package q5;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class q5p1 {

    WebDriver driver;

    @Test(priority = 1)
    public void openBrowser() {
        // ChromeDriver must be in PATH or set here
        // Example: System.setProperty("webdriver.chrome.driver", "/usr/local/bin/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        System.out.println("Browser opened.");
    }

    @Test(priority = 2)
    public void launchDuckDuckGo() {
        driver.get("https://duckduckgo.com/");
        System.out.println("DuckDuckGo launched. URL: " + driver.getCurrentUrl());
    }

    @Test(priority = 3)
    public void performSearchAndClickFirstLink() throws InterruptedException {

        // Locate search box and enter query
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Facebook");
        searchBox.sendKeys(Keys.ENTER);

        System.out.println("Search submitted for 'Facebook'.");

        Thread.sleep(3000); // wait for results to load

        // Click first search result using XPath
        WebElement firstResult = driver.findElement(
                By.xpath("(//a[@data-testid='result-title-a'])[1]")
        );
        System.out.println("First result text: " + firstResult.getText());

        firstResult.click();
        System.out.println("Clicked the first search result.");

        Thread.sleep(4000); // wait for Facebook page to load
    }

    @Test(priority = 4)
    public void verifyFacebookPageTitle() {
        String title = driver.getTitle();
        System.out.println("Current page title: " + title);

        Assert.assertTrue(title.toLowerCase().contains("facebook"),
                "Expected title to contain 'Facebook' but got: " + title);

        System.out.println("Facebook page title verification complete.");
    }

    @Test(priority = 5)
    public void closeBrowser() {
        driver.quit();
        System.out.println("Browser closed successfully.");
    }
}
