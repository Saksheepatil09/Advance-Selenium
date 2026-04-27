package Assignment;

import static org.testng.Assert.assertTrue;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assign3 {

	@Test
	public void main() throws IOException, InterruptedException
	{
		 SoftAssert soft = new SoftAssert();

	      String expected_url="https://demowebshop.tricentis.com/";
       ChromeDriver driver=new ChromeDriver();
       driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
       driver.get("https://demowebshop.tricentis.com/");
	    driver.findElement(By.className("ico-login")).click();
	    driver.findElement(By.id("Email")).sendKeys("sakshee123@gmail.com");
	    driver.findElement(By.name("Password")).sendKeys("Sakshee@123");
	    driver.findElement(By.cssSelector(".button-1.login-button")).click();
	 Thread.sleep(1000);
			
			driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
			
			Thread.sleep(3000);
			
			driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
			Thread.sleep(2000);
			
            driver.findElement(By.xpath("//input[@class='recipient-name']")).sendKeys("Manikandan Sir");
            Thread.sleep(2000);
            
            driver.findElement(By.xpath("//input[@class='recipient-email']")).sendKeys("manikandan@gmail.com");
            Thread.sleep(2000);
            
            driver.findElement(By.xpath("//input[@id='add-to-cart-button-2']")).click();
            Thread.sleep(5000);
            
            driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
            Thread.sleep(2000);
            
            WebElement giftcard = driver.findElement(By.xpath("(//a[text()='$25 Virtual Gift Card'])[2]"));
            String text = giftcard.getText();
//            System.out.println(text);
            
            if (text.equals("$25 Virtual Gift Card")) {
				WebElement remove = driver.findElement(By.xpath("//input[@name='removefromcart']"));
				remove.click();
				assertTrue(remove.isSelected(),"It is not Gift Card" );
				System.out.println("It is an 25$ Virtual Gift Card ,Successfully added to Shopping cart.");
				System.out.println();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//input[@name='updatecart']")).click();
			}
            else {
				System.out.println("It is not an 25$ Virtual Gift Card.");
			}
            
            Thread.sleep(2000);
            driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
			
			Thread.sleep(2000);
			
			driver.quit();
            
            
	}
}