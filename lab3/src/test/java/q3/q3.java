package q3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class q3 {

    @Test
    public void getEmailTag() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com");
        WebElement email = driver.findElement(By.id("email"));
        System.out.println("Tag name of email field: " + email.getTagName());
        driver.quit();
    }
}

