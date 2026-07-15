package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingFileUpload {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/upload");

        WebElement upload_file = driver.findElement(By.id("file-upload"));
        upload_file.sendKeys("C:\\Users\\khani\\OneDrive\\Desktop\\Git.docx");
        driver.findElement(By.id("file-submit")).click();

        String msg = driver.findElement(By.tagName("h3")).getText();
        System.out.println(msg);

        driver.quit();
    }
}
