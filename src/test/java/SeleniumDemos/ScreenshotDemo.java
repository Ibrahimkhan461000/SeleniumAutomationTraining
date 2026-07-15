package SeleniumDemos;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class ScreenshotDemo {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://jqueryui.com/");

        Actions action = new Actions(driver);

        driver.findElement(By.linkText("Droppable")).click();

        WebElement frame = driver.findElement(By.className("demo-frame"));
        driver.switchTo().frame(frame);

        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));

        action.dragAndDrop(source, target).perform();

        TakesScreenshot ss = (TakesScreenshot) driver;
        File calenderSS = ss.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(calenderSS, new File(System.getProperty("user.dir") + "/src/test/screenshots/Jqueryss.png"));

        System.out.println("Screenshot captured!!!");

        driver.quit();
    }
}
