package TestNgDemos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class Before_After_TestDemo {

    WebDriver driver;

    @Test
    public void openFlipkart(){

        driver.get("https://www.flipkart.com/");

        String title = driver.getTitle();
        System.out.println("Title is" + title);

    }

    @Test
    public void openMyntra(){

        driver.get("https://www.myntra.com/");

        String title = driver.getTitle();
        System.out.println("Title is" + title);

    }

    @Test
    public void openLifestyle(){

        driver.get("https://www.lifestylestores.com/in/en/");

        String title = driver.getTitle();
        System.out.println("Title is" + title);

    }

    @Test
    public void openNykaa(){

        driver.get("https://www.nykaafashion.com/");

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
