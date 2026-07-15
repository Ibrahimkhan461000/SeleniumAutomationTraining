package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingRadioBtn {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

        WebElement radio_Btn = driver.findElement(By.xpath("//input[@value='f']"));

        if(!radio_Btn.isSelected()){
            System.out.println("radio button is not selected");
            radio_Btn.click();
        }

        if(radio_Btn.isSelected()){
            System.out.println("radio button is selected");
        }

        driver.quit();
    }
}
