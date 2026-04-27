package Assignment;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Assign1 {

    public static WebDriver driver = null;

    @Test
    public void dwsTest() throws InterruptedException {

        // Open browser
        driver = new ChromeDriver();

        // Maximize
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Enter DWS
        String expected_url = "https://demowebshop.tricentis.com/";
        driver.get(expected_url);

        // Verify URL
        assertEquals(driver.getCurrentUrl(), expected_url);

        // Perform Login
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("sakshee123@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Sakshee@123");
        driver.findElement(By.cssSelector(".button-1.login-button")).click();

        Thread.sleep(3000);

        // Click radio buttons one by one

        WebElement excellent = driver.findElement(By.id("pollanswers-1"));
        WebElement good = driver.findElement(By.id("pollanswers-2"));
        WebElement bad = driver.findElement(By.id("pollanswers-3"));
        WebElement poor = driver.findElement(By.id("pollanswers-4"));

        excellent.click();
        assertTrue(excellent.isSelected(), "Excellent not selected");

        good.click();
        assertTrue(good.isSelected(), "Good not selected");

        bad.click();
        assertTrue(bad.isSelected(), "Bad not selected");

        poor.click();
        assertTrue(poor.isSelected(), "Poor not selected");

        driver.findElement(By.className("ico-logout")).click();

        driver.quit();
    }
}