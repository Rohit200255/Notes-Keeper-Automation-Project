package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Account extends BasePage {
    public Account(WebDriver dr){
        super(dr);
    }
    @FindBy(xpath = "//b[normalize-space()='User account created successfully']")
    WebElement validationMsgElement;

    public String validationMsg() {
        return validationMsgElement.getText();
    }
}
