package TestNgDemos.POMDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    private WebDriver driver;

    @FindBy(name="username")
    WebElement userName;
    @FindBy(name="password")
    WebElement userPass;
    @FindBy(xpath="//button[@type='submit']")
    WebElement loginBtn;

    public LoginPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username){
        userName.sendKeys(username);
    }

    public void enterPassword(String password){
        userPass.sendKeys(password);
    }

    public void clickLoginBtn(){
        loginBtn.click();
    }
}
