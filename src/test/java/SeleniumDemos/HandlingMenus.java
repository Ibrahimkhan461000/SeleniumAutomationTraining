package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandlingMenus {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.className("oxd-button")).click();

        List<WebElement> menus = driver.findElements(By.xpath("//ul[@class='oxd-main-menu']/li/a"));

        for (WebElement menu : menus) {
            System.out.println(menu.getText());
        }

        driver.findElement(By.className("oxd-userdropdown-icon")).click();
        driver.findElement(By.linkText("Logout")).click();

        driver.quit();
    }
}
