package Assignment;

import static org.testng.Assert.assertTrue;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assign4 {

	@Test
	public void footer() throws IOException, InterruptedException
	{
		 SoftAssert soft = new SoftAssert();
	 String expected_url="https://demowebshop.tricentis.com/";
         WebDriver driver=new ChromeDriver();
         driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
         driver.get("https://demowebshop.tricentis.com/");
         String parentHandle = driver.getWindowHandle();
		    driver.findElement(By.className("ico-login")).click();
		    driver.findElement(By.id("Email")).sendKeys("sakshee123@gmail.com");
		    driver.findElement(By.name("Password")).sendKeys("Sakshee@123");
		    driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(1000);
			Actions act = new Actions(driver);
			act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
			Thread.sleep(2000);
			
			WebElement fb = driver.findElement(By.xpath("//a[text()='Facebook']"));
			fb.click();
			soft.assertTrue(fb.isDisplayed(), "Facebook is not Displayed.");
			System.out.println("Facebook Page is displayed successfully");
			System.out.println();
			Thread.sleep(3000);
			driver.switchTo().window(parentHandle);
			Thread.sleep(1000);
			
			WebElement twitter = driver.findElement(By.xpath("//a[text()='Twitter']"));
			twitter.click();
			soft.assertTrue(twitter.isDisplayed(), "Twitter is not displayed.");
			System.out.println("Twitter Page is Displayed Successfully.");
			System.out.println();
			Thread.sleep(3000);
			driver.switchTo().window(parentHandle);
			Thread.sleep(1000);
			
			WebElement yt = driver.findElement(By.xpath("//a[text()='YouTube']"));
			yt.click();
			soft.assertTrue(yt.isDisplayed(), "Youtube is not displayed.");
			System.out.println("Youtube Page id Displayed Successfully.");
			System.out.println();
			Thread.sleep(3000);
			driver.switchTo().window(parentHandle);
			Thread.sleep(1000);
			
			WebElement google = driver.findElement(By.xpath("//a[text()='Google+']"));
			google.click();
			soft.assertTrue(google.isDisplayed(),"Google is not displayed.");
			System.out.println("Google page is displayed Successfully.");
			System.out.println();
			Thread.sleep(3000);
			driver.switchTo().window(parentHandle);
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//a[@class='ico-logout']")).click();	
		    Thread.sleep(2000);
			driver.quit();
				
	}
}