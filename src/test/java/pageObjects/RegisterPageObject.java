package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class RegisterPageObject extends BasePage {

    public RegisterPageObject(WebDriver dr){
        super(dr);
    }

    @FindBy(xpath = "//a[contains(text(),'Home - My Notes - The App for Automation Testing P')]")
    WebElement homeElement;

    @FindBy(xpath = "//input[@id='name']")
    WebElement setName;

    @FindBy(xpath = "//input[@id='email']")
    WebElement setEmail;

    @FindBy(xpath = "//input[@id='password']" )
    WebElement setPassword;

    @FindBy(xpath = "//input[@id='confirmPassword']")
    WebElement setConfirmPwd;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement clickRegisterBtn;

    @FindBy(xpath = "//div[@class=\"toast-body\"]")
    List<WebElement> errorElement;

    public void setSetName(String name){
        setName.sendKeys(name);
    }

    public void setEmail(String email){
        setEmail.sendKeys(email);
    }

    public void SetPassword(String pwd){
        setPassword.sendKeys(pwd);
    }

    public void SetConfirmPwd(String pwd){
        setConfirmPwd.sendKeys(pwd);
    }

    public void ClickRegister(){
        clickRegisterBtn.click();
    }
    public int popUpRegister() {
//		System.out.println(errorElement.isDisplayed());
//		System.out.println("Content "+errorElement.getText().toString());
        System.out.println(errorElement.size());
        return errorElement.size();
    }
        public void anchorLink() {
            homeElement.click();
        }
    }


