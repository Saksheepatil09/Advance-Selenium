package Assertion;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
// Import the SoftAssert class from TestNG
import org.testng.asserts.SoftAssert;

public class Soft { 

    public WebDriver driver = null; 

    @Test
    public void mainTest() throws InterruptedException {
        SoftAssert soft = new SoftAssert();

        soft.assertNull(driver, "Driver should be null ");
        System.out.println("It Contains Null");

        String expected_url = "https://demowebshop.tricentis.com/"; 
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://demowebshop.tricentis.com/");

        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("admin123@gmail.com");
        driver.findElement(By.name("Password")).sendKeys("Admin123");
        driver.findElement(By.cssSelector(".button-1.login-button")).click();
        Thread.sleep(3000);

        String actual_url = driver.getCurrentUrl();
        
        soft.assertEquals(actual_url, expected_url, "The actual URL does not match the expected URL");
        System.out.println("I am in DWS ");

        WebElement excellent = driver.findElement(By.id("pollanswers-1")); 
        excellent.click();
        soft.assertTrue(excellent.isSelected(),"Excellent radio button is not selected");
        //soft.assertFalse(excellent.isSelected(),"Excellent radio button is selected");
        System.out.println("Excellent radio button is not selected");
        soft.assertAll(); 
        
        driver.quit();
    }
}



//click all the ecommerce links which is present in the footer section except rss
//verify whether all the links has been opened in a diff tabs
//logout close


//click on the gift card product page and after clicking all the gift card to the shopping cart 
//