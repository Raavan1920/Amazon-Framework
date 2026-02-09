package testscripts;

import base.PredefinedActions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.LoginAndAccountPage;

public class TestBase {

    @BeforeMethod
    void startBrowser(){
        PredefinedActions.initialiseBrowser("https://amazon.in");
    }

    LoginAndAccountPage getLoginAccountPageObject(){

        return new LoginAndAccountPage();
    }
}
