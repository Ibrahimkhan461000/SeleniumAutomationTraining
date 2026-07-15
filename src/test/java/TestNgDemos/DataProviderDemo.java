package TestNgDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class DataProviderDemo {

    WebDriver driver;

    @DataProvider
    public Object[][] getLoginData() {
        return new Object[][] {
                new Object[] { "standard_user", "secret_sauce" },
                new Object[] { "ibrahim", "ibrahim123" },
                new Object[] { "standard_user", "secret_sauce" },
        };

    }

    @Test(dataProvider = "getLoginData")
    public void login(String un, String ps) {
        driver.findElement(By.id("user-name")).sendKeys(un);
        driver.findElement(By.id("password")).sendKeys(ps);
        driver.findElement(By.id("login-button")).click();
    }

    @BeforeMethod
    public void clearTextBoxes() {
        driver.findElement(By.id("user-name")).clear();
        driver.findElement(By.id("password")).clear();

    }

    @AfterMethod
    public void logout() {
        if (driver.getCurrentUrl().contains("inventory")) {
            driver.findElement(By.id("react-burger-menu-btn")).click();
            driver.findElement(By.linkText("Logout")).click();

            System.out.println("Login Successful!!!");
        }
        else {
            System.out.println("Invalid credetionals!!!");
        }
    }

    @BeforeTest
    public void beforeTest() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");
    }

    @AfterTest
    public void afterTest() {
        driver.close();
    }
}
