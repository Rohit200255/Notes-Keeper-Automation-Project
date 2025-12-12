package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePageObject extends BasePage{

    public HomePageObject(WebDriver dr){
        super(dr);
    }


    @FindBy(xpath = "//a[@class='btn btn-outline-secondary btn-lg px-4']")
    WebElement RegisterBtn;

    @FindBy(xpath = "//a[@class='btn btn-primary btn-lg px-4 me-md-2']")
    WebElement LoginBtn;


    public void GoToRegistrationPage(){
        RegisterBtn.click();
    }
    public void LoginPage(){
        LoginBtn.click();
    }
}
