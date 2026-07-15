package TestNgDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class KeywordDrivenDemo {

    WebDriver driver;
    File file;
    FileInputStream fis;
    Properties prop;

    @Test
    public void LoginTest(){
        driver.findElement(By.id(prop.getProperty("userName"))).sendKeys("student");
        driver.findElement(By.id(prop.getProperty("userPass"))).sendKeys("Password123");
        driver.findElement(By.id(prop.getProperty("loginBtn"))).click();
    }

    @BeforeTest
    public void setUp() throws IOException {

        file = new File("src/test/java/TestNgDemos/MyLocators.properties");
        fis = new FileInputStream(file);
        prop = new Properties();
        prop.load(fis);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(prop.getProperty("url"));
    }

    @AfterTest
    public void tearDown(){
        driver.quit();
    }
}
