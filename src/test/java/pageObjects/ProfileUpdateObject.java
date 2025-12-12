package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProfileUpdateObject extends BasePage{

    public ProfileUpdateObject(WebDriver dr){
        super(dr);
    }

    @FindBy(xpath = "//input[@name='name']")
    WebElement Username;
    @FindBy(xpath = "//input[@name='company']")
    WebElement companyName;
    @FindBy(xpath = "//input[@name='phone']")
    WebElement phoneNumber;
    @FindBy(xpath = "//button[normalize-space()='Update profile']")
    WebElement update_btnElement;

    public void updateCompanyName(String cname){
        companyName.clear();
        companyName.sendKeys(cname);
    }

    public void updateUserName(String name){
        Username.clear();
        Username.sendKeys(name);
    }

    public void updatePhone(String phone){
        phoneNumber.clear();
        phoneNumber.sendKeys(phone);
    }

    public void UpdateButton(){
        update_btnElement.click();
    }

}
