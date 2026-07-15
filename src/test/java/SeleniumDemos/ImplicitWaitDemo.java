package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ImplicitWaitDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.className("oxd-button")).click();

        if (driver.getCurrentUrl().contains("dashboard")) {
            driver.findElement(By.className("oxd-userdropdown-icon")).click();
            driver.findElement(By.linkText("Logout")).click();
            System.out.println("Login Successful");
        }
        else{
            System.out.println("Login Failed");
        }

        driver.quit();
    }
}
