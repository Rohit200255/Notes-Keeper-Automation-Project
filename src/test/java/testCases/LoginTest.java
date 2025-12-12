package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePageObject;
import pageObjects.LoginPageObject;
import pageObjects.MyNotesPageObject;
import testBase.BaseClass;

public class LoginTest extends BaseClass {



    @Test
    public void login() throws InterruptedException {


        HomePageObject hp = new HomePageObject(dr);
        // Initialize the Login page object
        LoginPageObject lgLogin = new LoginPageObject(dr);
        MyNotesPageObject nst = new MyNotesPageObject(dr);

        Thread.sleep(3000);
        // Perform login actions
//        lgLogin.reg_login();
        hp.LoginPage();
        lgLogin.setEmail(properties.getProperty("loginMail"));
        lgLogin.SetPassword(properties.getProperty("loginPass"));
        lgLogin.LoginSubmit();

        Thread.sleep(2000);
        String logo_txt = nst.logo();
        Assert.assertEquals(logo_txt.trim(), "MyNotes");

        //logout
//        nst.logout();
    }

    @Test(priority = 1, enabled = false)
    public void logout() {
        if (dr != null) {
            BaseClass.quitDriver();
        }
    }
}