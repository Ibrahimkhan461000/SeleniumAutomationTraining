package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class LocateByTagName {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.google.com/");

        List<WebElement> google_links = driver.findElements(By.tagName("a"));

        for(WebElement links : google_links) {
            System.out.println(links.getText());
        }

        driver.quit();
    }
}
