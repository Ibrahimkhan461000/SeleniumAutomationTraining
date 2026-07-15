package TestNgDemos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class OnlineShoppingAppsTest {

    @Test
    public void openFlipkart(){

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.flipkart.com/");

        String title = driver.getTitle();
        System.out.println("Title is" + title);

        driver.quit();
    }

    @Test
    public void openMyntra(){

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.myntra.com/");

        String title = driver.getTitle();
        System.out.println("Title is" + title);

        driver.quit();
    }

    @Test
    public void openLifestyle(){

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.lifestylestores.com/in/en/");

        String title = driver.getTitle();
        System.out.println("Title is" + title);

        driver.quit();
    }

    @Test
    public void openNykaa(){

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.nykaafashion.com/");

        String title = driver.getTitle();
        System.out.println("Title is" + title);

        driver.quit();
    }
}
