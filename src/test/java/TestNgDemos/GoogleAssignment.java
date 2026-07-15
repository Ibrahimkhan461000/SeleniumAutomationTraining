package TestNgDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class GoogleAssignment {

    WebDriver driver;

    @Test(groups = "TopLinks")
    public void gmailTest(){
        driver.findElement(By.linkText("Gmail")).click();
    }

    @Test(groups = "TopLinks")
    public void imageTest(){
        driver.findElement(By.linkText("Images")).click();
    }

    @Test(groups = "TopLinks")
    public void storeTest(){
        driver.findElement(By.linkText("Store")).click();
    }

    @Test(groups = "BottomLinks")
    public void adTest(){
        driver.findElement(By.partialLinkText("Ad")).click();
    }

    @Test(groups = "BottomLinks")
    public void searchTest(){
        driver.findElement(By.partialLinkText("How")).click();
    }

    @Test(groups = "BottomLinks")
    public void termsTest(){
        driver.findElement(By.linkText("Terms")).click();
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
        driver.get("https://google.com");
        System.out.println("Title: " + driver.getTitle());
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        System.out.println("Title: " + driver.getTitle());
    }

    @BeforeTest
    public void setUp(){

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    @AfterTest
    public void tearDown(){
        driver.quit();
    }
}
