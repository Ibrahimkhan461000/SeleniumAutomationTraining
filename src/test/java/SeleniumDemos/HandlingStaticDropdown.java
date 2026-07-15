package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingStaticDropdown {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

        WebElement dropdown = driver.findElement(By.id("country"));

        Select country = new Select(dropdown);
        country.selectByVisibleText("Iran");

        Thread.sleep(3000);

        country.selectByValue("107");
        Thread.sleep(3000);
        country.selectByIndex(5);
        Thread.sleep(3000);

        driver.quit();
    }
}
