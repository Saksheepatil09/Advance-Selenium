package Pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class LogInModule {
	
	@Test
	
	public void main1() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15, 0));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Login log = new Login(driver);
		log.username().sendKeys("Admin");
		log.password().sendKeys("admin123");
		log.loginButton().click();
		
	}

}
