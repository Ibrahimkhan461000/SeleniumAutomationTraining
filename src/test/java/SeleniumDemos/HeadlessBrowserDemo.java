package SeleniumDemos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class HeadlessBrowserDemo {

    public static void main(String[] args) {

        ChromeOptions op = new ChromeOptions();
        op.addArguments("--headless");

        WebDriver driver = new ChromeDriver(op);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.selenium.dev/downloads/");

        String title =  driver.getTitle();
        System.out.println("Title is: " + title);

        if (title.contains("Downloads")) {
            System.out.println("Test Case Passed");
        }
        else {
            System.out.println("Test Case Failed");
        }

        driver.quit();
    }
}
