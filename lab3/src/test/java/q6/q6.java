package q6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class q6 {

    @Test
    public void executeSessionOne() {
        WebDriver driver = new ChromeDriver();
        driver.get("http://demo.guru99.com/V4/");
        driver.findElement(By.name("uid")).sendKeys("Driver 1");
        driver.quit();
    }

    @Test
    public void executeSessionTwo() {
        WebDriver driver = new ChromeDriver();
        driver.get("http://demo.guru99.com/V4/");
        driver.findElement(By.name("uid")).sendKeys("Driver 2");
        driver.quit();
    }

    @Test
    public void executeSessionThree() {
        WebDriver driver = new ChromeDriver();
        driver.get("http://demo.guru99.com/V4/");
        driver.findElement(By.name("uid")).sendKeys("Driver 3");
        driver.quit();
    }
}

