package testCases;

import org.testng.annotations.Test;

import pageObjects.AddNotesPageObject;
import pageObjects.HomePageObject;
import pageObjects.LoginPageObject;
import pageObjects.MyNotesPageObject;
import testBase.BaseClass;


public class AddNotesTest extends BaseClass {
        @Test
        public void AddNotes() throws InterruptedException {
            AddNotesPageObject na=new AddNotesPageObject(dr);
            MyNotesPageObject noteHome = new MyNotesPageObject(dr);
            HomePageObject hp = new HomePageObject(dr);
            LoginPageObject lg = new LoginPageObject(dr);

            Thread.sleep(3000);
            hp.LoginPage();

            lg.setEmail("rd250@gmail.com");
            lg.SetPassword("Rohit123");
            Thread.sleep(5000);
            lg.LoginSubmit();

            Thread.sleep(5000);
            noteHome.goToNotes();
            na.selectNotes("Home");
            na.notes_title("Office Issue");
            na.notes_desc("Hey wake me up at 3:30");
            na.note_created();
            System.out.println(na.totalNotes());
        }
    }
