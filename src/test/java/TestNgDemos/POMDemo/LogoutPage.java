package TestNgDemos.POMDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {

    private WebDriver driver;

    @FindBy(xpath="//span[@class='oxd-userdropdown-tab']")
    WebElement userDropdown;
    @FindBy(xpath = "//a[text() = 'Logout']")
    WebElement logoutBtn;

    public LogoutPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickProfileDropdown(){
        userDropdown.click();
    }

    public void clickLogoutBtn(){
        logoutBtn.click();
    }
}
