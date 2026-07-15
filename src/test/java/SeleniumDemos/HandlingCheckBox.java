package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingCheckBox {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        WebElement checkbox = driver.findElement(By.id("checkBoxOption2"));

        if(!checkbox.isSelected()){
            System.out.println("Checkbox is not selected");
            checkbox.click();
        }

        if(checkbox.isSelected()){
            System.out.println("Checkbox is selected");
        }

        driver.quit();
    }
}
