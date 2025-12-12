package testCases;

import org.testng.annotations.Test;
import pageObjects.HomePageObject;
import pageObjects.LoginPageObject;
import pageObjects.MyNotesPageObject;
import pageObjects.ProfileUpdateObject;
import testBase.BaseClass;

public class ProfileUpdateTest extends BaseClass {


    @Test
    public void updateProfile() throws InterruptedException{

        MyNotesPageObject mnp = new MyNotesPageObject(dr);
        ProfileUpdateObject profileUpdate = new ProfileUpdateObject(dr);
        HomePageObject hp = new HomePageObject(dr);

        LoginPageObject lgLogin = new LoginPageObject(dr);

        Thread.sleep(3000);
        hp.LoginPage();
        Thread.sleep(2000);
        lgLogin.setEmail(properties.getProperty("loginMail"));
        lgLogin.SetPassword(properties.getProperty("loginPass"));
        lgLogin.LoginSubmit();

        Thread.sleep(2000);
        mnp.goToProfile();
        Thread.sleep(2000);
        profileUpdate.updateUserName("Rohit Update");
        profileUpdate.updatePhone("9876543210");
        profileUpdate.updateCompanyName("Matricons Private Limited.");
        profileUpdate.updateUserName("RohitUpdateProfile");

        profileUpdate.UpdateButton();

    }




}
