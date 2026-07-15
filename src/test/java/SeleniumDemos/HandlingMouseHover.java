package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class HandlingMouseHover {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://istqb.in/");

        Actions action = new Actions(driver);

        WebElement spmenu = driver.findElement(By.linkText("SPECIALIST"));
        action.moveToElement(spmenu).perform();

        List<WebElement> menus = driver.findElements(By.xpath("//ul[@class='sp-dropdown-items']/li/a"));

        for (WebElement menu : menus) {
            System.out.println(menu.getText());
        }

        driver.quit();
    }
}
