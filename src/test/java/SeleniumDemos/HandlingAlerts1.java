package SeleniumDemos;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingAlerts1 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        Alert alert;

        driver.findElement(By.id("name")).sendKeys("ibrahim");
        driver.findElement(By.id("confirmbtn")).click();

        alert = driver.switchTo().alert();
        String alertText = alert.getText();
        System.out.println(alertText);

        //alert.accept();
        alert.dismiss();

        driver.quit();
    }
}
