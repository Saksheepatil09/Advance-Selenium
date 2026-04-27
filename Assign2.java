package Assignment;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Assign2 {

    WebDriver driver;

    @Test
    public void testDWS() throws InterruptedException {

        // Open browser
        driver = new ChromeDriver();

        // Maximize
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open DWS
        driver.get("https://demowebshop.tricentis.com/");

        // Login
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("sakshee123@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Sakshee@123");
        driver.findElement(By.cssSelector(".button-1.login-button")).click();

        Thread.sleep(3000);

        // Click Digital Downloads
        driver.findElement(By.partialLinkText("Digital downloads")).click();

        // Add all products to cart
        List<WebElement> addToCartButtons = driver.findElements(By.cssSelector("input[value='Add to cart']"));

        for (WebElement btn : addToCartButtons) {
            btn.click();
            Thread.sleep(1000);
        }

        // Go to Shopping Cart
        driver.findElement(By.className("ico-cart")).click();

        // Get all product prices
        List<WebElement> prices = driver.findElements(By.cssSelector("span.product-unit-price"));

        double maxPrice = 0;
        int maxIndex = 0;

        for (int i = 0; i < prices.size(); i++) {
            String priceText = prices.get(i).getText().replace("$", "").trim();
            double price = Double.parseDouble(priceText);

            if (price > maxPrice) {
                maxPrice = price;
                maxIndex = i;
            }
        }

        // Remove highest price product
        List<WebElement> removeCheckbox = driver.findElements(By.name("removefromcart"));
        removeCheckbox.get(maxIndex).click();

        driver.findElement(By.name("updatecart")).click();

        Thread.sleep(2000);

        // Verify product removed
        List<WebElement> updatedPrices = driver.findElements(By.cssSelector("span.product-unit-price"));

        boolean removed = true;

        for (WebElement p : updatedPrices) {
            if (p.getText().contains(String.valueOf(maxPrice))) {
                removed = false;
                break;
            }
        }

        assertTrue(removed, "Highest price product NOT removed");

        // Logout
        driver.findElement(By.className("ico-logout")).click();

        // Close browser
        driver.quit();
    }
}