package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandlingDynamicDropdown {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        driver.findElement(By.id("autosuggest")).sendKeys("ind");

        List<WebElement> countries = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));

        for(WebElement country : countries){
            if (country.getText().equalsIgnoreCase("India")) {
                System.out.println("Selected Country: " + country.getText());
                country.click();
                break;
            }
        }
        driver.quit();
    }
}
