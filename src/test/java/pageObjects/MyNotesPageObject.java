package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyNotesPageObject extends BasePage{
    public MyNotesPageObject(WebDriver dr){
        super(dr);
    }

    @FindBy(xpath = "//a[@class='navbar-brand mb-2 mb-sm-0 logo_title']")
    WebElement myNotesLogo;

    @FindBy(xpath = "//a[@class='btn btn-outline-primary me-2 mb-2 mb-sm-0']")
    WebElement viewProfile;


    @FindBy(xpath = "//button[normalize-space()='Logout']")
    WebElement logout;

    @FindBy(xpath = " //button[normalize-space()='+ Add Note']")
    WebElement addNotes;


    public void goToNotes(){
        addNotes.click();
    }

    public void logout(){
        logout.click();
    }
    public void goToProfile(){
        viewProfile.click();
    }
    public String logo(){
        return myNotesLogo.getText();
    }

}
