
package testCases;

import Utilities.DP;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.*;
import testBase.BaseClass;

public class RegistrationTest extends BaseClass {

    @Test(dataProvider = "data-provider", dataProviderClass = DP.class)
    public void userRegistration(String mail, String pass, String name) throws InterruptedException {
        HomePageObject hP = new HomePageObject(dr);
        RegisterPageObject rg = new RegisterPageObject(dr);
        Account account = new Account(dr);
        LoginPageObject lgLogin = new LoginPageObject(dr);
        MyNotesPageObject nst = new MyNotesPageObject(dr);
        SoftAssert sAssert = new SoftAssert();

        /*
         * Earlier was using this when not dealing with DP.java String emailString =
         * "rd250@gmail.com"; UUID randomUuid = UUID.randomUUID()
         */

        try {

            Thread.sleep(3000);

            hP.GoToRegistrationPage();
            rg.setEmail(mail);
            rg.SetPassword(pass);
            rg.setSetName(name);
            rg.SetConfirmPwd(pass);
            rg.ClickRegister();

            if (rg.popUpRegister() > 0) {
                sAssert.assertTrue(false);// fail as it is already registered
                rg.anchorLink();
            } else {
                System.out.println("trying login");
                hP.LoginPage();
                lgLogin.setEmail(mail);
                lgLogin.SetPassword(pass);
                lgLogin.LoginSubmit();

                Thread.sleep(1000);
                String logo_txt = nst.logo();
                Assert.assertEquals(logo_txt.trim(), "MyNotes");

                // logOut

            }
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Some other error");
            e.printStackTrace();
        } finally {
            sAssert.assertAll();
        }

//		sAssert.assertEquals(account.validationMsg(), "User account created successfully");

        // Perform login actions
//		lgLogin.reg_login();
//		lgLogin.inputmail(mail);
//		lgLogin.inputpass(pass);
//		lgLogin.login_click();
//
//		Thread.sleep(1000);
//		String logo_txt = nst.logo_verification();
//		Assert.assertEquals(logo_txt.trim(), "MyNotes");
//
//		// logOut
//		lgLogOut.logOut();

        // valiate did all the testCase passsed or not
//		sAssert.assertAll();
    }
}