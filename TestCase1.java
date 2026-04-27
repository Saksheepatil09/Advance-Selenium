package Annotation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import static org.testng.Assert.fail;

public class TestCase1 {
	@Test
	public void main1() {
		WebDriver driver  = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type ='submit']")).click();
		WebElement applyLeave = driver.findElement(By.xpath("//button[@title='Apply Leave']"));
		if(applyLeave.isEnabled()) {
			applyLeave.click();
		}
		else {
			driver.close();
			fail("apply leave button is disabled and that is defect");
		}
		driver.close();
	}

}
