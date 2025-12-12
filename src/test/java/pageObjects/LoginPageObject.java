package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPageObject extends BasePage{


    public LoginPageObject(WebDriver dr){
        super(dr);
    }

    @FindBy(xpath = "//input[@id='email']")
    WebElement setEmail;

    @FindBy(xpath = "//input[@id='password']" )
    WebElement setPassword;

    @FindBy(xpath = "//button[@type='submit']") WebElement ClickLogin;

    public void setEmail(String email){
        setEmail.sendKeys(email);
    }

    public void SetPassword(String pwd){
        setPassword.sendKeys(pwd);
    }
    public void LoginSubmit(){
        ClickLogin.click();
    }
}
