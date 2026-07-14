package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class locateByClassName {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.google.com/");

        WebElement google_Search = driver.findElement(By.className("gLFyf"));
        google_Search.sendKeys("selenium");
        google_Search.sendKeys(Keys.ENTER);
    }
}
