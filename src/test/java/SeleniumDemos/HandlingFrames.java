package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingFrames {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        WebElement frame = driver.findElement(By.id("courses-iframe"));

        driver.switchTo().frame(frame);

        driver.findElement(By.linkText("Courses")).click();
        WebElement text = driver.findElement(By.xpath("//h2[text()='Browse products']"));
        System.out.println(text.getText());

        driver.quit();
    }
}
