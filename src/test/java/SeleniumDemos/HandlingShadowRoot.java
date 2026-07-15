package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingShadowRoot {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/?m=1");

        SearchContext ss = driver.findElement(By.id("shadow_host")).getShadowRoot();
        ss.findElement(By.cssSelector("input[type='text']")).sendKeys("ibrahim");

        Thread.sleep(3000);

        driver.quit();
    }
}
