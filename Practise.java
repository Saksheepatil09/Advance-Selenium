package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Practise {

    @DataProvider(name = "practise")
    public Object[][] sender() throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream("C:/SeleniumFile/New Microsoft Excel Worksheet (2).xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet1");
        Object[][] obj = new Object[3][2];
        obj[0][0] = sh.getRow(0).getCell(0).toString();
        obj[0][1] = sh.getRow(0).getCell(1).toString();
        obj[1][0] = sh.getRow(1).getCell(0).toString();
        obj[1][1] = sh.getRow(1).getCell(1).toString();
        obj[2][0] = sh.getRow(2).getCell(0).toString();
        obj[2][1] = sh.getRow(2).getCell(1).toString();

        return obj;
    }

    @Test(dataProvider = "practise")
    public void receiver(String username, String password) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys(username);
        driver.findElement(By.name("Password")).sendKeys(password);
        driver.findElement(By.cssSelector(".button-1.login-button")).click();
        Thread.sleep(3000);
        driver.quit();
        System.out.println("Even Numbers:");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
        System.out.println("Odd Numbers:");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }
        
        System.out.println("Prime Numbers:");
        for (int i = 1; i <= 10; i++) {
            int count = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 2) {
                System.out.println(i);
            }
        }
        
    }
}