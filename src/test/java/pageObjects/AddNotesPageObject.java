package pageObjects;

import org.apache.commons.math3.analysis.function.Add;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class AddNotesPageObject extends BasePage{

    public AddNotesPageObject(WebDriver dr){
        super(dr);
    }

    @FindBy(xpath = "//select[@id='category']")
    WebElement categoryElement;

    @FindBy(xpath = "//div[@data-testid=\"notes-list\"]//div[@class='col-12 col-sm-12 col-md-6 col-lg-4 mb-3']")
    List<WebElement> totalNotesElements;

    @FindBy(xpath = "//input[@id='title']")WebElement title_Element;
    @FindBy(xpath = "//textarea[@id='description']") WebElement descriptionElement;
    @FindBy(xpath = "//button[normalize-space()='Create']") WebElement createElement;
    @FindBy(xpath = "//button[normalize-space()='Cancel']") WebElement cancelElement;

    @FindBy(xpath = "//a[@class='navbar-brand mb-2 mb-sm-0 logo_title']")
    WebElement myNotesLogo;



    public void selectNotes(String drop_txt) {
        Select scSelect=new Select(categoryElement);
        scSelect.selectByVisibleText(drop_txt);
    }

    public void notes_title(String title) {
        title_Element.clear();
        title_Element.sendKeys(title);
    }

    public void notes_desc(String desc) {
        descriptionElement.clear();
        descriptionElement.sendKeys(desc);
    }

    public void note_created() throws InterruptedException {
        Thread.sleep(1000);
		createElement.submit();
    }

    public void note_cancel() {
        cancelElement.click();
    }

    public int totalNotes() {
        return totalNotesElements.size();
    }
    public void clickLogo(){
        myNotesLogo.click();
    }

}


