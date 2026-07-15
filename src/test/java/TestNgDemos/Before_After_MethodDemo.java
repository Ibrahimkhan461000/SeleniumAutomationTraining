package TestNgDemos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class Before_After_MethodDemo {

    WebDriver driver;

    @Test(priority = 3)
    public void testFlipkart() {
        driver.get("https://www.flipkart.com/");
    }

    @Test(priority = 1)
    public void testMyntra() {
        driver.get("https://www.myntra.com/");
    }

    @Test(priority = 2)
    public void testAmazon() {
        driver.get("https://www.lifestylestores.com/in/en/");
    }

    @Test(priority = 4)
    public void testNykaa() {
        driver.get("https://www.nykaa.com/");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Before Method");
    }

    @AfterMethod
    public void printTitle(){
        String title = driver.getTitle();
        System.out.println("Title is" + title);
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
