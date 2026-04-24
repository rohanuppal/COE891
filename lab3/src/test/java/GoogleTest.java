import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class GoogleTest {

    WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver(); // ChromeDriver is in PATH
        driver.get("https://www.google.com");
    }

    @Test
    public void verifyTitle() {
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);
        Assert.assertEquals(title, "Google");
    }

    @AfterTest
    public void teardown() {
        driver.quit();
    }
}
