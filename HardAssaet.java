package Assertion;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssaet {
	@Test
	public void main() throws InterruptedException {
	 String expected_url="https://demowebshop.tricentis.com/";
         WebDriver driver=new ChromeDriver();
         driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
         driver.get("https://demowebshop.tricentis.com/");
		String actual_url=driver.getCurrentUrl();
		assertEquals(actual_url, expected_url);
        System.out.println("I am in DWS ");
}

}